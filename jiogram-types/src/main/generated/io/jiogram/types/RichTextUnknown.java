package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * A {@link RichText} variant unknown to this library version.
 * Holds the raw {@code type} value and all other fields as they were received.
 */
@JsonDeserialize
@JsonSerialize(using = UnknownVariant.Serializer.class)
public record RichTextUnknown(
    @JsonProperty("type") @Nullable String type,
    @JsonAnySetter Map<String, Object> data
) implements RichText, UnknownVariant {

    public RichTextUnknown {
        data = data == null ? Map.of() : Collections.unmodifiableMap(new LinkedHashMap<>(data));
    }

    @Override
    public String discriminatorName() {
        return "type";
    }

    @Override
    public @Nullable String discriminatorValue() {
        return type;
    }
}
