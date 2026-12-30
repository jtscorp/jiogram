package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Verifies a user on behalf of the organization which is represented by the bot. Returns True on
 * success.
 *
 * @see <a href="https://core.telegram.org/bots/api#verifyuser">verifyUser in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class VerifyUser implements TelegramMethod<Boolean> {

    @JsonProperty("user_id")
    private final long userId;

    @JsonProperty("custom_description")
    private final @Nullable String customDescription;

    @JsonProperty("custom_description_parse_mode")
    private final @Nullable ParseMode customDescriptionParseMode;

    @JsonProperty("custom_description_entities")
    private final @Nullable List<MessageEntity> customDescriptionEntities;

    /**
     * Creates a new {@code VerifyUser} instance.
     *
     * @param userId Unique identifier of the target user
     * @param customDescription Custom description for the verification; 0-70 characters. Must be
     *     empty if the organization isn't allowed to provide a custom verification description.
     * @param customDescriptionParseMode Mode for parsing entities in the custom description. See
     *     formatting options for more details. Only 'text_link' entities are supported.
     * @param customDescriptionEntities A JSON-serialized list of special entities that appear in
     *     the custom description, which can be specified instead of custom_description_parse_mode.
     *     Only 'text_link' entities are supported.
     */
    @JsonCreator
    public VerifyUser(
            @JsonProperty("user_id") long userId,
            @JsonProperty("custom_description") @Nullable String customDescription,
            @JsonProperty("custom_description_parse_mode") @Nullable ParseMode customDescriptionParseMode,
            @JsonProperty("custom_description_entities") @Nullable List<MessageEntity> customDescriptionEntities) {
        this.userId = userId;
        this.customDescription = customDescription;
        this.customDescriptionParseMode = customDescriptionParseMode;
        this.customDescriptionEntities = customDescriptionEntities;
    }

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

    /**
     * Unique identifier of the target user
     */
    public long userId() {
        return userId;
    }

    /**
     * Custom description for the verification; 0-70 characters. Must be empty if the organization
     * isn't allowed to provide a custom verification description.
     */
    public @Nullable String customDescription() {
        return customDescription;
    }

    /**
     * Mode for parsing entities in the custom description. See formatting options for more details.
     * Only 'text_link' entities are supported.
     */
    public @Nullable ParseMode customDescriptionParseMode() {
        return customDescriptionParseMode;
    }

    /**
     * A JSON-serialized list of special entities that appear in the custom description, which can
     * be specified instead of custom_description_parse_mode. Only 'text_link' entities are
     * supported.
     */
    public @Nullable List<MessageEntity> customDescriptionEntities() {
        return customDescriptionEntities;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VerifyUser)) {
            return false;
        }
        VerifyUser that = (VerifyUser) o;
        return this.userId == that.userId
                && Objects.equals(this.customDescription, that.customDescription)
                && Objects.equals(this.customDescriptionParseMode, that.customDescriptionParseMode)
                && Objects.equals(this.customDescriptionEntities, that.customDescriptionEntities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.userId, this.customDescription, this.customDescriptionParseMode, this.customDescriptionEntities);
    }

    @Override
    public String toString() {
        return "VerifyUser[userId=" + this.userId
                + ", customDescription=" + this.customDescription
                + ", customDescriptionParseMode=" + this.customDescriptionParseMode
                + ", customDescriptionEntities=" + this.customDescriptionEntities
                + "]";
    }
}
