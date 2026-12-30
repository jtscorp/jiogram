package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Verifies a user on behalf of the organization which is represented by the bot. Returns True on
 * success.
 *
 * @param userId Unique identifier of the target user
 * @param customDescription Custom description for the verification; 0-70 characters. Must be empty
 *     if the organization isn't allowed to provide a custom verification description.
 * @param customDescriptionParseMode Mode for parsing entities in the custom description. See
 *     formatting options for more details. Only 'text_link' entities are supported.
 * @param customDescriptionEntities A JSON-serialized list of special entities that appear in the
 *     custom description, which can be specified instead of custom_description_parse_mode. Only
 *     'text_link' entities are supported.
 * @see <a href="https://core.telegram.org/bots/api#verifyuser">verifyUser in the Bot API</a>
 */
public record VerifyUser(
    @JsonProperty("user_id") long userId,
    @JsonProperty("custom_description") @Nullable String customDescription,
    @JsonProperty("custom_description_parse_mode") @Nullable ParseMode customDescriptionParseMode,
    @JsonProperty("custom_description_entities") @Nullable List<MessageEntity> customDescriptionEntities
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "verifyUser";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static VerifyUser of(long userId) {
        return new VerifyUser(userId, null, null, null);
    }

    public VerifyUser withUserId(long userId) {
        return new VerifyUser(userId, customDescription, customDescriptionParseMode, customDescriptionEntities);
    }

    public VerifyUser withCustomDescription(@Nullable String customDescription) {
        return new VerifyUser(userId, customDescription, customDescriptionParseMode, customDescriptionEntities);
    }

    public VerifyUser withCustomDescriptionParseMode(@Nullable ParseMode customDescriptionParseMode) {
        return new VerifyUser(userId, customDescription, customDescriptionParseMode, customDescriptionEntities);
    }

    public VerifyUser withCustomDescriptionEntities(@Nullable List<MessageEntity> customDescriptionEntities) {
        return new VerifyUser(userId, customDescription, customDescriptionParseMode, customDescriptionEntities);
    }
}
