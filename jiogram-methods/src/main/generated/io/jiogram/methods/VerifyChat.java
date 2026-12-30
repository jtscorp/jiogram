package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Verifies a chat on behalf of the organization which is represented by the bot. Returns True on
 * success.
 *
 * @see <a href="https://core.telegram.org/bots/api#verifychat">verifyChat in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class VerifyChat implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("custom_description")
    private final @Nullable String customDescription;

    @JsonProperty("custom_description_parse_mode")
    private final @Nullable ParseMode customDescriptionParseMode;

    @JsonProperty("custom_description_entities")
    private final @Nullable List<MessageEntity> customDescriptionEntities;

    /**
     * Creates a new {@code VerifyChat} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target bot,
     *     supergroup, or channel in the format &#64;username. Channel direct messages chats can't
     *     be verified.
     * @param customDescription Custom description for the verification; 0-70 characters. Must be
     *     empty if the organization isn't allowed to provide a custom verification description.
     * @param customDescriptionParseMode Mode for parsing entities in the custom description. See
     *     formatting options for more details. Only 'text_link' entities are supported.
     * @param customDescriptionEntities A JSON-serialized list of special entities that appear in
     *     the custom description, which can be specified instead of custom_description_parse_mode.
     *     Only 'text_link' entities are supported.
     */
    @JsonCreator
    public VerifyChat(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("custom_description") @Nullable String customDescription,
            @JsonProperty("custom_description_parse_mode") @Nullable ParseMode customDescriptionParseMode,
            @JsonProperty("custom_description_entities") @Nullable List<MessageEntity> customDescriptionEntities) {
        this.chatId = chatId;
        this.customDescription = customDescription;
        this.customDescriptionParseMode = customDescriptionParseMode;
        this.customDescriptionEntities = customDescriptionEntities;
    }

    @Override
    public String apiMethod() {
        return "verifyChat";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static VerifyChat of(ChatId chatId) {
        return new VerifyChat(chatId, null, null, null);
    }

    /**
     * Unique identifier for the target chat or username of the target bot, supergroup, or channel
     * in the format &#64;username. Channel direct messages chats can't be verified.
     */
    public ChatId chatId() {
        return chatId;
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

    public VerifyChat withChatId(ChatId chatId) {
        return new VerifyChat(chatId, customDescription, customDescriptionParseMode, customDescriptionEntities);
    }

    public VerifyChat withCustomDescription(@Nullable String customDescription) {
        return new VerifyChat(chatId, customDescription, customDescriptionParseMode, customDescriptionEntities);
    }

    public VerifyChat withCustomDescriptionParseMode(@Nullable ParseMode customDescriptionParseMode) {
        return new VerifyChat(chatId, customDescription, customDescriptionParseMode, customDescriptionEntities);
    }

    public VerifyChat withCustomDescriptionEntities(@Nullable List<MessageEntity> customDescriptionEntities) {
        return new VerifyChat(chatId, customDescription, customDescriptionParseMode, customDescriptionEntities);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VerifyChat)) {
            return false;
        }
        VerifyChat that = (VerifyChat) o;
        return Objects.equals(this.chatId, that.chatId)
                && Objects.equals(this.customDescription, that.customDescription)
                && Objects.equals(this.customDescriptionParseMode, that.customDescriptionParseMode)
                && Objects.equals(this.customDescriptionEntities, that.customDescriptionEntities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.customDescription, this.customDescriptionParseMode, this.customDescriptionEntities);
    }

    @Override
    public String toString() {
        return "VerifyChat[chatId=" + this.chatId
                + ", customDescription=" + this.customDescription
                + ", customDescriptionParseMode=" + this.customDescriptionParseMode
                + ", customDescriptionEntities=" + this.customDescriptionEntities
                + "]";
    }
}
