package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.InlineKeyboardMarkup;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit only the reply markup of an ephemeral message. Note that it is not
 * guaranteed that the user will receive the message edit event, especially if they are offline. On
 * success, True is returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#editephemeralmessagereplymarkup">editEphemeralMessageReplyMarkup in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EditEphemeralMessageReplyMarkup implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("receiver_user_id")
    private final long receiverUserId;

    @JsonProperty("ephemeral_message_id")
    private final long ephemeralMessageId;

    @JsonProperty("reply_markup")
    private final @Nullable InlineKeyboardMarkup replyMarkup;

    /**
     * Creates a new {@code EditEphemeralMessageReplyMarkup} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param receiverUserId Identifier of the user who received the message
     * @param ephemeralMessageId Identifier of the ephemeral message to edit
     * @param replyMarkup A JSON-serialized object for an inline keyboard
     */
    @JsonCreator
    public EditEphemeralMessageReplyMarkup(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("receiver_user_id") long receiverUserId,
            @JsonProperty("ephemeral_message_id") long ephemeralMessageId,
            @JsonProperty("reply_markup") @Nullable InlineKeyboardMarkup replyMarkup) {
        this.chatId = chatId;
        this.receiverUserId = receiverUserId;
        this.ephemeralMessageId = ephemeralMessageId;
        this.replyMarkup = replyMarkup;
    }

    @Override
    public String apiMethod() {
        return "editEphemeralMessageReplyMarkup";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static EditEphemeralMessageReplyMarkup of(ChatId chatId, long receiverUserId, long ephemeralMessageId) {
        return new EditEphemeralMessageReplyMarkup(chatId, receiverUserId, ephemeralMessageId, null);
    }

    /**
     * Unique identifier for the target chat or username of the target supergroup in the format
     * &#64;username
     */
    public ChatId chatId() {
        return chatId;
    }

    /**
     * Identifier of the user who received the message
     */
    public long receiverUserId() {
        return receiverUserId;
    }

    /**
     * Identifier of the ephemeral message to edit
     */
    public long ephemeralMessageId() {
        return ephemeralMessageId;
    }

    /**
     * A JSON-serialized object for an inline keyboard
     */
    public @Nullable InlineKeyboardMarkup replyMarkup() {
        return replyMarkup;
    }

    public EditEphemeralMessageReplyMarkup withChatId(ChatId chatId) {
        return new EditEphemeralMessageReplyMarkup(chatId, receiverUserId, ephemeralMessageId, replyMarkup);
    }

    public EditEphemeralMessageReplyMarkup withReceiverUserId(long receiverUserId) {
        return new EditEphemeralMessageReplyMarkup(chatId, receiverUserId, ephemeralMessageId, replyMarkup);
    }

    public EditEphemeralMessageReplyMarkup withEphemeralMessageId(long ephemeralMessageId) {
        return new EditEphemeralMessageReplyMarkup(chatId, receiverUserId, ephemeralMessageId, replyMarkup);
    }

    public EditEphemeralMessageReplyMarkup withReplyMarkup(@Nullable InlineKeyboardMarkup replyMarkup) {
        return new EditEphemeralMessageReplyMarkup(chatId, receiverUserId, ephemeralMessageId, replyMarkup);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EditEphemeralMessageReplyMarkup)) {
            return false;
        }
        EditEphemeralMessageReplyMarkup that = (EditEphemeralMessageReplyMarkup) o;
        return Objects.equals(this.chatId, that.chatId)
                && this.receiverUserId == that.receiverUserId
                && this.ephemeralMessageId == that.ephemeralMessageId
                && Objects.equals(this.replyMarkup, that.replyMarkup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.receiverUserId, this.ephemeralMessageId, this.replyMarkup);
    }

    @Override
    public String toString() {
        return "EditEphemeralMessageReplyMarkup[chatId=" + this.chatId
                + ", receiverUserId=" + this.receiverUserId
                + ", ephemeralMessageId=" + this.ephemeralMessageId
                + ", replyMarkup=" + this.replyMarkup
                + "]";
    }
}
