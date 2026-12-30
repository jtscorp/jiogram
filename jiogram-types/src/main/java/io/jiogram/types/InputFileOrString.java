package io.jiogram.types;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;

/**
 * Represents a parameter that can be either an {@link InputFile} or a String
 * (file_id or URL).
 */
@JsonSerialize(using = InputFileOrString.Serializer.class)
@JsonDeserialize(using = InputFileOrString.Deserializer.class)
public sealed interface InputFileOrString permits InputFileOrString.OfInputFile, InputFileOrString.OfString {

    static InputFileOrString of(InputFile file) {
        return new OfInputFile(file);
    }

    static InputFileOrString of(String fileIdOrUrl) {
        return new OfString(fileIdOrUrl);
    }

    record OfInputFile(InputFile file) implements InputFileOrString {}
    record OfString(String value) implements InputFileOrString {}

    final class Serializer extends ValueSerializer<InputFileOrString> {
        @Override
        public void serialize(InputFileOrString value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
            switch (value) {
                // Through the context (not gen.writePOJO) so InputFile.Serializer
                // sees the session's InputFile.Attachments attribute.
                case OfInputFile(InputFile file) -> ctxt.writeValue(gen, file);
                case OfString(String stringValue) -> gen.writeString(stringValue);
            }
        }
    }

    final class Deserializer extends ValueDeserializer<InputFileOrString> {
        @Override
        public InputFileOrString deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
            // Telegram only ever sends file_id / URL strings; an upload never comes back.
            if (p.currentToken() != JsonToken.VALUE_STRING) {
                return ctxt.reportInputMismatch(InputFileOrString.class,
                    "Expected a file_id or URL string, got %s", p.currentToken());
            }
            return new OfString(p.getString());
        }
    }
}
