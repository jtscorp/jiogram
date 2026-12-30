package io.jiogram.types;

import org.jspecify.annotations.Nullable;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.jsontype.TypeSerializer;

import java.util.Map;

/**
 * Implemented by the generated {@code *Unknown} records: the fallback variant of a
 * discriminated union (e.g. {@link ChatMember}, {@link ReactionType}) for values the
 * Bot API added after this library was generated. Receiving such a value no longer
 * fails deserialization of the whole update.
 */
public interface UnknownVariant {

    /**
     * Returns the JSON name of the discriminator field (e.g. {@code "type"}, {@code "status"}).
     */
    String discriminatorName();

    /**
     * Returns the raw discriminator value as received, or null if it was missing.
     */
    @Nullable String discriminatorValue();

    /**
     * Returns all fields other than the discriminator, as received.
     */
    Map<String, Object> data();

    /**
     * Writes the variant back in its original JSON shape. The union's type id is
     * ignored: the raw discriminator value is written instead.
     */
    final class Serializer extends ValueSerializer<UnknownVariant> {
        @Override
        public void serialize(UnknownVariant value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
            gen.writeStartObject();
            if (value.discriminatorValue() != null) {
                gen.writeStringProperty(value.discriminatorName(), value.discriminatorValue());
            }
            for (Map.Entry<String, Object> entry : value.data().entrySet()) {
                ctxt.defaultSerializeProperty(entry.getKey(), entry.getValue(), gen);
            }
            gen.writeEndObject();
        }

        @Override
        public void serializeWithType(UnknownVariant value, JsonGenerator gen, SerializationContext ctxt,
                                      TypeSerializer typeSer) throws JacksonException {
            serialize(value, gen, ctxt);
        }
    }
}
