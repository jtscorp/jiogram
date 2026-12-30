package io.jiogram.types;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.annotation.JsonDeserialize;
import tools.jackson.databind.annotation.JsonSerialize;

/**
 * Represents a Telegram chat identifier, which can be either a numeric ID or a
 * string username (e.g. {@code "@channelusername"}).
 */
@JsonSerialize(using = ChatId.Serializer.class)
@JsonDeserialize(using = ChatId.Deserializer.class)
public sealed interface ChatId permits ChatId.OfLong, ChatId.OfString {

    /**
     * Creates a ChatId from a numeric ID.
     */
    static ChatId of(long id) {
        return new OfLong(id);
    }

    /**
     * Creates a ChatId from a string username.
     */
    static ChatId of(String username) {
        return new OfString(username);
    }

    record OfLong(long id) implements ChatId {}
    record OfString(String username) implements ChatId {}

    final class Serializer extends ValueSerializer<ChatId> {
        @Override
        public void serialize(ChatId value, JsonGenerator gen, SerializationContext ctxt) throws JacksonException {
            switch (value) {
                case OfLong(long id) -> gen.writeNumber(id);
                case OfString(String username) -> gen.writeString(username);
            }
        }
    }

    final class Deserializer extends ValueDeserializer<ChatId> {
        @Override
        public ChatId deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
            return switch (p.currentToken()) {
                case VALUE_NUMBER_INT -> new OfLong(p.getLongValue());
                case VALUE_STRING -> new OfString(p.getString());
                default -> throw ctxt.weirdStringException(p.getString(), ChatId.class,
                        "Expected number or string for ChatId");
            };
        }
    }
}
