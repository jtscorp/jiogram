package io.jiogram.codegen;

import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.TypeName;
import io.jiogram.codegen.model.FieldDefinition;
import io.jiogram.codegen.model.TypeDefinition;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Generates Java source files from {@link TypeDefinition} objects.
 * <p>
 * Supports three generation modes:
 * <ul>
 *   <li>Regular type &rarr; Java record</li>
 *   <li>Discriminated union parent &rarr; sealed interface</li>
 *   <li>Discriminated union subtype &rarr; record implementing parent interface</li>
 * </ul>
 */
public final class TypeGenerator {

    private static final String NULLABLE_PACKAGE = "org.jspecify.annotations";
    private static final String JACKSON_ANNOTATION_PACKAGE = "com.fasterxml.jackson.annotation";
    private static final String JACKSON_DATABIND_ANNOTATION_PACKAGE = "tools.jackson.databind.annotation";

    /** Types that should implement the ReplyMarkup marker interface. */
    private static final Set<String> REPLY_MARKUP_TYPES = Set.of(
            "InlineKeyboardMarkup", "ReplyKeyboardMarkup", "ReplyKeyboardRemove", "ForceReply"
    );

    /**
     * Types that should implement a marker interface (not in UnionRegistry subtypes).
     * Map from interface name to the set of implementing type names.
     */
    private static final Map<String, Set<String>> INTERFACE_IMPLEMENTATIONS = Map.of(
            "InputMessageContent", Set.of(
                    "InputTextMessageContent", "InputRichMessageContent",
                    "InputLocationMessageContent", "InputVenueMessageContent",
                    "InputContactMessageContent", "InputInvoiceMessageContent",
                    "InputWidgetMessageContent", "InputSharedWidgetMessageContent"
            )
    );

    private final TypeMapper typeMapper;
    private final String basePackage;

    /**
     * Creates a new TypeGenerator.
     *
     * @param typeMapper  resolves Telegram types to JavaPoet types
     * @param basePackage the Java package for generated types
     */
    public TypeGenerator(TypeMapper typeMapper, String basePackage) {
        this.typeMapper = Objects.requireNonNull(typeMapper, "typeMapper must not be null");
        this.basePackage = Objects.requireNonNull(basePackage, "basePackage must not be null");
    }

    /**
     * Generates a Java source file for the given type definition and writes it to the output directory.
     *
     * @param type      the type definition to generate
     * @param outputDir the root output directory for generated sources
     * @throws IOException if writing the file fails
     */
    public void generate(TypeDefinition type, File outputDir) throws IOException {
        Objects.requireNonNull(type, "type must not be null");
        Objects.requireNonNull(outputDir, "outputDir must not be null");

        String source = generateToString(type);

        Path packageDir = outputDir.toPath().resolve(basePackage.replace('.', '/'));
        Files.createDirectories(packageDir);
        Files.writeString(packageDir.resolve(type.name() + ".java"), source);

        if (UnionRegistry.isDiscriminatedUnion(type.name()) && hasUnknownVariant(UnionRegistry.get(type.name()))) {
            Files.writeString(packageDir.resolve(unknownVariantName(type.name()) + ".java"),
                    generateUnknownVariant(type.name()));
        }
    }

    /**
     * Generates a Java source string for the given type definition.
     *
     * @param type the type definition to generate
     * @return the generated Java source code
     */
    public String generateToString(TypeDefinition type) {
        Objects.requireNonNull(type, "type must not be null");

        if (UnionRegistry.isDiscriminatedUnion(type.name())) {
            return generateSealedInterface(type);
        } else if (UnionRegistry.isSubtype(type.name())) {
            return generateSubtypeRecord(type);
        } else {
            return generateRecord(type);
        }
    }

    private String generateRecord(TypeDefinition type) {
        Set<String> imports = new TreeSet<>();
        List<Withers.Component> witherComponents = new ArrayList<>();
        List<String> components = buildRecordComponents(type.name(), type.fields(), null, null, imports, witherComponents);

        // Collect all interfaces this type should implement
        List<String> interfaces = new ArrayList<>();
        if (REPLY_MARKUP_TYPES.contains(type.name())) {
            interfaces.add("ReplyMarkup");
        }
        String additionalIface = getAdditionalInterface(type.name());
        if (additionalIface != null) {
            interfaces.add(additionalIface);
        }

        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(basePackage).append(";\n\n");
        for (String imp : imports) {
            sb.append("import ").append(imp).append(";\n");
        }
        if (!imports.isEmpty()) {
            sb.append("\n");
        }
        sb.append(Javadoc.render(type.description(), type.fields(), type.name()));
        sb.append("public record ").append(type.name()).append("(\n");
        sb.append(String.join(",\n", components));
        sb.append("\n)");
        if (!interfaces.isEmpty()) {
            sb.append(" implements ").append(String.join(", ", interfaces));
        }
        sb.append(recordBody(type.name(), witherComponents, null, null));

        return sb.toString();
    }

    private String generateSealedInterface(TypeDefinition type) {
        UnionRegistry.UnionInfo unionInfo = UnionRegistry.get(type.name());
        boolean hasSubtypes = !unionInfo.subtypes().isEmpty();

        // When there are no registered subtypes, generate a plain interface
        // (e.g. InputMessageContent which has subtypes but no discriminator)
        if (!hasSubtypes) {
            return generatePlainInterface(type);
        }

        if (isRichTextUnion(type.name())) {
            return generateRichTextSealedInterface(type, unionInfo);
        }

        boolean isValueBasedDiscriminator = isValueBasedDiscriminator(unionInfo);

        Set<String> imports = new TreeSet<>();
        imports.add(JACKSON_ANNOTATION_PACKAGE + ".JsonTypeInfo");
        if (isValueBasedDiscriminator) {
            imports.add(JACKSON_DATABIND_ANNOTATION_PACKAGE + ".JsonTypeIdResolver");
        } else {
            imports.add(JACKSON_ANNOTATION_PACKAGE + ".JsonSubTypes");
        }

        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(basePackage).append(";\n\n");
        for (String imp : imports) {
            sb.append("import ").append(imp).append(";\n");
        }
        sb.append("\n");
        sb.append(Javadoc.render(type.description(), List.of(), type.name()));

        if (isValueBasedDiscriminator) {
            // @JsonTypeInfo with CUSTOM resolver, reading the existing discriminator
            // property and keeping it visible so the subtype's record component
            // is still populated by the default deserializer.
            sb.append("@JsonTypeInfo(use = JsonTypeInfo.Id.CUSTOM, property = \"")
                    .append(unionInfo.discriminator())
                    .append("\", include = JsonTypeInfo.As.EXISTING_PROPERTY, visible = true)\n");
            sb.append("@JsonTypeIdResolver(").append(type.name()).append("TypeIdResolver.class)\n");
        } else {
            // @JsonTypeInfo — visible so subtypes (and the Unknown fallback) receive
            // the discriminator value; unrecognised values fall back to defaultImpl
            // instead of failing the whole update.
            sb.append("@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = \"")
                    .append(unionInfo.discriminator())
                    .append("\", visible = true, defaultImpl = ")
                    .append(unknownVariantName(type.name())).append(".class)\n");

            // @JsonSubTypes — entries are sorted alphabetically by discriminator
            // value to keep generated output deterministic across JVM runs (the
            // input map is built from Map.of(...), which has unspecified iteration
            // order between processes).
            sb.append("@JsonSubTypes({\n");
            List<Map.Entry<String, String>> entries = new ArrayList<>(unionInfo.subtypes().entrySet());
            entries.sort(Map.Entry.comparingByKey());
            for (int i = 0; i < entries.size(); i++) {
                Map.Entry<String, String> entry = entries.get(i);
                sb.append("    @JsonSubTypes.Type(value = ").append(entry.getValue()).append(".class, name = \"")
                        .append(UnionRegistry.wireName(type.name(), entry.getKey())).append("\")");
                if (i < entries.size() - 1) {
                    sb.append(",");
                }
                sb.append("\n");
            }
            sb.append("})\n");
        }

        // sealed interface declaration with permits — same deterministic
        // ordering by discriminator key, so the permits clause matches the
        // @JsonSubTypes ordering above.
        sb.append("public sealed interface ").append(type.name());

        String permits = unionInfo.subtypes().entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(Map.Entry::getValue)
                .collect(Collectors.joining(", "));
        if (!isValueBasedDiscriminator) {
            permits += ", " + unknownVariantName(type.name());
        }
        sb.append(" permits ").append(permits);

        sb.append(" {}\n");

        return sb.toString();
    }

    /**
     * The body of a type record: an {@code of(...)} factory and the withers.
     *
     * @param fixedField the subtype's discriminator component, filled in by {@code of(...)}; or null
     * @param fixedValue the Java expression of its value
     */
    private static String recordBody(String recordName, List<Withers.Component> components,
                                     String fixedField, String fixedValue) {
        String body = staticFactory(recordName, components, fixedField, fixedValue)
                + Withers.render(recordName, components);
        return body.isEmpty() ? " {}\n" : " {\n" + body + "}\n";
    }

    /**
     * {@code of(...)} taking only the required components (optional ones start as null), so a
     * value can be built from there with the withers. Generated when it is shorter than the
     * canonical constructor: when there is an optional component or a discriminator to fill in.
     */
    private static String staticFactory(String recordName, List<Withers.Component> components,
                                        String fixedField, String fixedValue) {
        boolean hasOptional = components.stream().anyMatch(Withers.Component::nullable);
        if (!hasOptional && fixedField == null) {
            return "";
        }
        List<String> parameters = new ArrayList<>();
        List<String> arguments = new ArrayList<>();
        for (Withers.Component component : components) {
            if (component.javaName().equals(fixedField)) {
                arguments.add(fixedValue);
            } else if (component.nullable()) {
                arguments.add("null");
            } else {
                parameters.add(component.type() + " " + component.javaName());
                arguments.add(component.javaName());
            }
        }
        return "\n    public static " + recordName + " of(" + String.join(", ", parameters) + ") {\n"
                + "        return new " + recordName + "(" + String.join(", ", arguments) + ");\n"
                + "    }\n";
    }

    /** The Java expression of a subtype's discriminator value, e.g. {@code InputMediaType.PHOTO}. */
    private static String discriminatorValue(String subtype, String parentName, List<Withers.Component> components) {
        UnionRegistry.UnionInfo info = UnionRegistry.get(parentName);
        String key = info.subtypes().entrySet().stream()
                .filter(entry -> entry.getValue().equals(subtype))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(subtype + " is not registered under " + parentName));
        String wireValue = UnionRegistry.wireName(parentName, key);
        String type = components.stream()
                .filter(component -> component.javaName().equals(info.discriminator()))
                .map(Withers.Component::type)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(subtype + " has no " + info.discriminator() + " field"));
        return type.equals("String")
                ? "\"" + wireValue + "\""
                : type + "." + EnumGenerator.toConstantName(wireValue);
    }

    private String generatePlainInterface(TypeDefinition type) {
        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(basePackage).append(";\n\n");
        sb.append(Javadoc.render(type.description(), List.of(), type.name()));
        sb.append("public interface ").append(type.name()).append(" {}\n");
        return sb.toString();
    }

    /**
     * Returns the interface name this type should implement via INTERFACE_IMPLEMENTATIONS,
     * or null if none.
     */
    private static String getAdditionalInterface(String typeName) {
        for (Map.Entry<String, Set<String>> entry : INTERFACE_IMPLEMENTATIONS.entrySet()) {
            if (entry.getValue().contains(typeName)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private String generateRichTextSealedInterface(TypeDefinition type, UnionRegistry.UnionInfo unionInfo) {
        Set<String> imports = new TreeSet<>();
        imports.add(JACKSON_ANNOTATION_PACKAGE + ".JsonValue");
        imports.add(JACKSON_DATABIND_ANNOTATION_PACKAGE + ".JsonDeserialize");
        imports.add("java.util.List");
        imports.add("java.util.Objects");

        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(basePackage).append(";\n\n");
        for (String imp : imports) {
            sb.append("import ").append(imp).append(";\n");
        }
        sb.append("\n");
        sb.append(Javadoc.render(type.description(), List.of(), type.name()));
        sb.append("@JsonDeserialize(using = RichTextDeserializer.class)\n");
        sb.append("public sealed interface ").append(type.name());

        String subtypes = unionInfo.subtypes().entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(Map.Entry::getValue)
                .collect(Collectors.joining(", "));
        sb.append(" permits RichText.Plain, RichText.Sequence, ").append(subtypes)
                .append(", ").append(unknownVariantName(type.name())).append(" {\n\n");
        sb.append("    /** Creates a plain-text {@link RichText} value. */\n");
        sb.append("    static RichText plain(String text) {\n");
        sb.append("        return new Plain(text);\n");
        sb.append("    }\n\n");
        sb.append("    /** Creates a sequence of {@link RichText} values. */\n");
        sb.append("    static RichText of(List<RichText> items) {\n");
        sb.append("        return new Sequence(items);\n");
        sb.append("    }\n\n");
        sb.append("    /** Creates a sequence of {@link RichText} values. */\n");
        sb.append("    static RichText of(RichText... items) {\n");
        sb.append("        return new Sequence(List.of(items));\n");
        sb.append("    }\n\n");
        sb.append("    /** Plain string variant of {@link RichText}. */\n");
        sb.append("    record Plain(@JsonValue String text) implements RichText {\n");
        sb.append("        public Plain {\n");
        sb.append("            Objects.requireNonNull(text, \"text must not be null\");\n");
        sb.append("        }\n");
        sb.append("    }\n\n");
        sb.append("    /** Array-of-RichText variant of {@link RichText}. */\n");
        sb.append("    record Sequence(@JsonValue List<RichText> items) implements RichText {\n");
        sb.append("        public Sequence {\n");
        sb.append("            items = List.copyOf(Objects.requireNonNull(items, \"items must not be null\"));\n");
        sb.append("        }\n");
        sb.append("    }\n");
        sb.append("}\n");
        return sb.toString();
    }

    private String generateSubtypeRecord(TypeDefinition type) {
        List<String> parents = UnionRegistry.parentsOf(type.name());
        String parentName = parents.get(0);
        UnionRegistry.UnionInfo parentInfo = UnionRegistry.get(parentName);

        // The discriminator is read into the component (the union is visible = true)
        // but never written from it: Jackson already writes the type id for the
        // concrete class, so serializing the component too would duplicate the key.
        // Exception: value-based discriminators and RichText (which uses a custom
        // deserializer without @JsonTypeInfo) must serialize their own discriminator field.
        boolean skipWriteDiscriminator = !isValueBasedDiscriminator(parentInfo) && !isRichTextUnion(parentName);
        String writeOnlyField = skipWriteDiscriminator ? parentInfo.discriminator() : null;
        String fixedField = isValueBasedDiscriminator(parentInfo) ? null : parentInfo.discriminator();

        Set<String> imports = new TreeSet<>();
        if (isRichTextUnion(parentName)) {
            imports.add(JACKSON_DATABIND_ANNOTATION_PACKAGE + ".JsonDeserialize");
        }
        List<Withers.Component> witherComponents = new ArrayList<>();
        List<String> components = buildRecordComponents(type.name(), type.fields(), writeOnlyField, fixedField, imports,
                witherComponents);

        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(basePackage).append(";\n\n");
        for (String imp : imports) {
            sb.append("import ").append(imp).append(";\n");
        }
        if (!imports.isEmpty()) {
            sb.append("\n");
        }
        sb.append(Javadoc.render(type.description(), type.fields(), type.name()));
        if (isRichTextUnion(parentName)) {
            sb.append("@JsonDeserialize\n");
        }
        sb.append("public record ").append(type.name()).append("(\n");
        sb.append(String.join(",\n", components));
        sb.append("\n) implements ").append(String.join(", ", parents)).append(recordBody(type.name(), witherComponents,
                fixedField, fixedField == null ? null : discriminatorValue(type.name(), parentName, witherComponents)));

        return sb.toString();
    }

    /**
     * Generates the fallback record for a discriminated union: it holds the raw
     * discriminator value plus every other field, and serializes back to the
     * original JSON shape via {@code UnknownVariant.Serializer}.
     */
    String generateUnknownVariant(String parentName) {
        String discriminator = UnionRegistry.get(parentName).discriminator();
        String name = unknownVariantName(parentName);

        StringBuilder sb = new StringBuilder();
        sb.append("package ").append(basePackage).append(";\n\n");
        sb.append("import ").append(JACKSON_ANNOTATION_PACKAGE).append(".JsonAnySetter;\n");
        sb.append("import ").append(JACKSON_ANNOTATION_PACKAGE).append(".JsonProperty;\n");
        if (isRichTextUnion(parentName)) {
            sb.append("import ").append(JACKSON_DATABIND_ANNOTATION_PACKAGE).append(".JsonDeserialize;\n");
        }
        sb.append("import ").append(JACKSON_DATABIND_ANNOTATION_PACKAGE).append(".JsonSerialize;\n");
        sb.append("import java.util.Collections;\n");
        sb.append("import java.util.LinkedHashMap;\n");
        sb.append("import java.util.Map;\n");
        sb.append("import ").append(NULLABLE_PACKAGE).append(".Nullable;\n\n");
        sb.append("/**\n");
        sb.append(" * A {@link ").append(parentName).append("} variant unknown to this library version.\n");
        sb.append(" * Holds the raw {@code ").append(discriminator)
                .append("} value and all other fields as they were received.\n");
        sb.append(" */\n");
        if (isRichTextUnion(parentName)) {
            sb.append("@JsonDeserialize\n");
        }
        sb.append("@JsonSerialize(using = UnknownVariant.Serializer.class)\n");
        sb.append("public record ").append(name).append("(\n");
        sb.append("    @JsonProperty(\"").append(discriminator).append("\") @Nullable String ")
                .append(discriminator).append(",\n");
        sb.append("    @JsonAnySetter Map<String, Object> data\n");
        sb.append(") implements ").append(parentName).append(", UnknownVariant {\n\n");
        sb.append("    public ").append(name).append(" {\n");
        sb.append("        data = data == null ? Map.of() : Collections.unmodifiableMap(new LinkedHashMap<>(data));\n");
        sb.append("    }\n\n");
        sb.append("    @Override\n");
        sb.append("    public String discriminatorName() {\n");
        sb.append("        return \"").append(discriminator).append("\";\n");
        sb.append("    }\n\n");
        sb.append("    @Override\n");
        sb.append("    public @Nullable String discriminatorValue() {\n");
        sb.append("        return ").append(discriminator).append(";\n");
        sb.append("    }\n");
        sb.append("}\n");

        return sb.toString();
    }

    static String unknownVariantName(String parentName) {
        return parentName + "Unknown";
    }

    private static boolean hasUnknownVariant(UnionRegistry.UnionInfo unionInfo) {
        return !unionInfo.subtypes().isEmpty() && !isValueBasedDiscriminator(unionInfo);
    }

    /**
     * Detects value-based discriminators (e.g. MaybeInaccessibleMessage's "date == 0"
     * pattern). These cannot be expressed with @JsonSubTypes because Jackson does exact
     * string matching on discriminator values; a hand-written TypeIdResolver bridges the gap.
     */
    private static boolean isValueBasedDiscriminator(UnionRegistry.UnionInfo unionInfo) {
        return unionInfo.subtypes().containsKey("nonzero");
    }

    /**
     * RichText can be a plain JSON String, a JSON Array of RichText, or a discriminated object.
     * It is handled by {@code RichTextDeserializer} instead of {@code @JsonTypeInfo}.
     */
    private static boolean isRichTextUnion(String typeName) {
        return "RichText".equals(typeName);
    }

    /**
     * Builds record component strings with annotations, collecting necessary imports.
     *
     * @param writeOnlyField JSON name of a field to mark {@code WRITE_ONLY} (the union
     *                       discriminator of a subtype), or {@code null}
     */
    /**
     * Returns the source of each record component and adds to {@code witherComponents} what
     * {@link Withers} needs to know about them.
     */
    private List<String> buildRecordComponents(String ownerTypeName, List<FieldDefinition> fields,
            String writeOnlyField, String fixedField, Set<String> imports, List<Withers.Component> witherComponents) {
        imports.add(JACKSON_ANNOTATION_PACKAGE + ".JsonProperty");

        List<String> components = new ArrayList<>();
        boolean hasOptionalRefField = false;

        for (FieldDefinition field : fields) {
            TypeName javaType = typeMapper.resolveTypeField(ownerTypeName, field);
            String typeString = resolveTypeString(javaType, imports);

            StringBuilder comp = new StringBuilder();
            if (field.name().equals(writeOnlyField)) {
                comp.append("    @JsonProperty(value = \"").append(field.name())
                        .append("\", access = JsonProperty.Access.WRITE_ONLY)");
            } else {
                comp.append("    @JsonProperty(\"").append(field.name()).append("\")");
            }

            boolean nullable = !field.required() && !javaType.isPrimitive();
            if (nullable) {
                comp.append(" @Nullable");
                hasOptionalRefField = true;
            }

            comp.append(" ").append(typeString).append(" ").append(field.javaName());
            components.add(comp.toString());
            // A subtype's discriminator is fixed by its class; changing it would make no sense.
            witherComponents.add(new Withers.Component(field.javaName(), typeString, nullable,
                    !field.name().equals(fixedField)));
        }

        if (hasOptionalRefField) {
            imports.add(NULLABLE_PACKAGE + ".Nullable");
        }

        return components;
    }

    /**
     * Converts a JavaPoet TypeName to a simple string for use in source code,
     * collecting necessary imports along the way.
     */
    private String resolveTypeString(TypeName typeName, Set<String> imports) {
        return switch (typeName) {
            case TypeName primitive when primitive.isPrimitive() -> primitive.toString();
            case com.squareup.javapoet.ParameterizedTypeName paramType -> {
                String rawString = resolveTypeString(paramType.rawType, imports);
                String args = paramType.typeArguments.stream()
                        .map(arg -> resolveTypeString(arg, imports))
                        .collect(Collectors.joining(", "));
                yield rawString + "<" + args + ">";
            }
            case ClassName className -> {
                String fullName = className.packageName() + "." + className.simpleName();
                if (!"java.lang".equals(className.packageName())) {
                    imports.add(fullName);
                }
                yield className.simpleName();
            }
            default -> typeName.box().toString();
        };
    }
}
