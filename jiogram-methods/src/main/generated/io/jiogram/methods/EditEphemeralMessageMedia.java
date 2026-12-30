package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.InlineKeyboardMarkup;
import io.jiogram.types.InputMedia;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit the media of an ephemeral message. Note that it is not guaranteed that
 * the user will receive the message edit event, especially if they are offline. On success, True is
 * returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#editephemeralmessagemedia">editEphemeralMessageMedia in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EditEphemeralMessageMedia implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("receiver_user_id")
    private final long receiverUserId;

    @JsonProperty("ephemeral_message_id")
    private final long ephemeralMessageId;

    @JsonProperty("media")
    private final InputMedia media;

    @JsonProperty("reply_markup")
    private final @Nullable InlineKeyboardMarkup replyMarkup;

    /**
     * Creates a new {@code EditEphemeralMessageMedia} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param receiverUserId Identifier of the user who received the message
     * @param ephemeralMessageId Identifier of the ephemeral message to edit
     * @param media A JSON-serialized object for the new media content of the message
     * @param replyMarkup A JSON-serialized object for an inline keyboard
     */
    @JsonCreator
    public EditEphemeralMessageMedia(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("receiver_user_id") long receiverUserId,
            @JsonProperty("ephemeral_message_id") long ephemeralMessageId,
            @JsonProperty("media") InputMedia media,
            @JsonProperty("reply_markup") @Nullable InlineKeyboardMarkup replyMarkup) {
        this.chatId = chatId;
        this.receiverUserId = receiverUserId;
        this.ephemeralMessageId = ephemeralMessageId;
        this.media = media;
        this.replyMarkup = replyMarkup;
    }

    @Override
    public String apiMethod() {
        return "editEphemeralMessageMedia";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static EditEphemeralMessageMedia of(ChatId chatId, long receiverUserId, long ephemeralMessageId, InputMedia media) {
        return new EditEphemeralMessageMedia(chatId, receiverUserId, ephemeralMessageId, media, null);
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
     * A JSON-serialized object for the new media content of the message
     */
    public InputMedia media() {
        return media;
    }

    /**
     * A JSON-serialized object for an inline keyboard
     */
    public @Nullable InlineKeyboardMarkup replyMarkup() {
        return replyMarkup;
    }

    public EditEphemeralMessageMedia withChatId(ChatId chatId) {
        return new EditEphemeralMessageMedia(chatId, receiverUserId, ephemeralMessageId, media, replyMarkup);
    }

    public EditEphemeralMessageMedia withReceiverUserId(long receiverUserId) {
        return new EditEphemeralMessageMedia(chatId, receiverUserId, ephemeralMessageId, media, replyMarkup);
    }

    public EditEphemeralMessageMedia withEphemeralMessageId(long ephemeralMessageId) {
        return new EditEphemeralMessageMedia(chatId, receiverUserId, ephemeralMessageId, media, replyMarkup);
    }

    public EditEphemeralMessageMedia withMedia(InputMedia media) {
        return new EditEphemeralMessageMedia(chatId, receiverUserId, ephemeralMessageId, media, replyMarkup);
    }

    public EditEphemeralMessageMedia withReplyMarkup(@Nullable InlineKeyboardMarkup replyMarkup) {
        return new EditEphemeralMessageMedia(chatId, receiverUserId, ephemeralMessageId, media, replyMarkup);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EditEphemeralMessageMedia)) {
            return false;
        }
        EditEphemeralMessageMedia that = (EditEphemeralMessageMedia) o;
        return Objects.equals(this.chatId, that.chatId)
                && this.receiverUserId == that.receiverUserId
                && this.ephemeralMessageId == that.ephemeralMessageId
                && Objects.equals(this.media, that.media)
                && Objects.equals(this.replyMarkup, that.replyMarkup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.receiverUserId, this.ephemeralMessageId, this.media, this.replyMarkup);
    }

    @Override
    public String toString() {
        return "EditEphemeralMessageMedia[chatId=" + this.chatId
                + ", receiverUserId=" + this.receiverUserId
                + ", ephemeralMessageId=" + this.ephemeralMessageId
                + ", media=" + this.media
                + ", replyMarkup=" + this.replyMarkup
                + "]";
    }
}
