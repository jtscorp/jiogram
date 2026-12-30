package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.InlineKeyboardMarkup;
import io.jiogram.types.InputRichMessage;
import io.jiogram.types.LinkPreviewOptions;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit an ephemeral text or rich message. Note that it is not guaranteed that
 * the user will receive the message edit event, especially if they are offline. On success, True is
 * returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#editephemeralmessagetext">editEphemeralMessageText in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EditEphemeralMessageText implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("receiver_user_id")
    private final long receiverUserId;

    @JsonProperty("ephemeral_message_id")
    private final long ephemeralMessageId;

    @JsonProperty("text")
    private final @Nullable String text;

    @JsonProperty("parse_mode")
    private final @Nullable ParseMode parseMode;

    @JsonProperty("entities")
    private final @Nullable List<MessageEntity> entities;

    @JsonProperty("rich_message")
    private final @Nullable InputRichMessage richMessage;

    @JsonProperty("link_preview_options")
    private final @Nullable LinkPreviewOptions linkPreviewOptions;

    @JsonProperty("reply_markup")
    private final @Nullable InlineKeyboardMarkup replyMarkup;

    /**
     * Creates a new {@code EditEphemeralMessageText} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param receiverUserId Identifier of the user who received the message
     * @param ephemeralMessageId Identifier of the ephemeral message to edit
     * @param text New text of the message, 1-4096 characters after entity parsing; required if
     *     rich_message isn't specified
     * @param parseMode Mode for parsing entities in the message text. See formatting options for
     *     more details.
     * @param entities A JSON-serialized list of special entities that appear in message text, which
     *     can be specified instead of parse_mode
     * @param richMessage New rich content of the message; required if text isn't specified
     * @param linkPreviewOptions Link preview generation options for the message
     * @param replyMarkup A JSON-serialized object for an inline keyboard
     */
    @JsonCreator
    public EditEphemeralMessageText(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("receiver_user_id") long receiverUserId,
            @JsonProperty("ephemeral_message_id") long ephemeralMessageId,
            @JsonProperty("text") @Nullable String text,
            @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
            @JsonProperty("entities") @Nullable List<MessageEntity> entities,
            @JsonProperty("rich_message") @Nullable InputRichMessage richMessage,
            @JsonProperty("link_preview_options") @Nullable LinkPreviewOptions linkPreviewOptions,
            @JsonProperty("reply_markup") @Nullable InlineKeyboardMarkup replyMarkup) {
        this.chatId = chatId;
        this.receiverUserId = receiverUserId;
        this.ephemeralMessageId = ephemeralMessageId;
        this.text = text;
        this.parseMode = parseMode;
        this.entities = entities;
        this.richMessage = richMessage;
        this.linkPreviewOptions = linkPreviewOptions;
        this.replyMarkup = replyMarkup;
    }

    @Override
    public String apiMethod() {
        return "editEphemeralMessageText";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static EditEphemeralMessageText of(ChatId chatId, long receiverUserId, long ephemeralMessageId) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, null, null, null, null, null, null);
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
     * New text of the message, 1-4096 characters after entity parsing; required if rich_message
     * isn't specified
     */
    public @Nullable String text() {
        return text;
    }

    /**
     * Mode for parsing entities in the message text. See formatting options for more details.
     */
    public @Nullable ParseMode parseMode() {
        return parseMode;
    }

    /**
     * A JSON-serialized list of special entities that appear in message text, which can be
     * specified instead of parse_mode
     */
    public @Nullable List<MessageEntity> entities() {
        return entities;
    }

    /**
     * New rich content of the message; required if text isn't specified
     */
    public @Nullable InputRichMessage richMessage() {
        return richMessage;
    }

    /**
     * Link preview generation options for the message
     */
    public @Nullable LinkPreviewOptions linkPreviewOptions() {
        return linkPreviewOptions;
    }

    /**
     * A JSON-serialized object for an inline keyboard
     */
    public @Nullable InlineKeyboardMarkup replyMarkup() {
        return replyMarkup;
    }

    public EditEphemeralMessageText withChatId(ChatId chatId) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withReceiverUserId(long receiverUserId) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withEphemeralMessageId(long ephemeralMessageId) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withText(@Nullable String text) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withParseMode(@Nullable ParseMode parseMode) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withEntities(@Nullable List<MessageEntity> entities) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withRichMessage(@Nullable InputRichMessage richMessage) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withLinkPreviewOptions(@Nullable LinkPreviewOptions linkPreviewOptions) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withReplyMarkup(@Nullable InlineKeyboardMarkup replyMarkup) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EditEphemeralMessageText)) {
            return false;
        }
        EditEphemeralMessageText that = (EditEphemeralMessageText) o;
        return Objects.equals(this.chatId, that.chatId)
                && this.receiverUserId == that.receiverUserId
                && this.ephemeralMessageId == that.ephemeralMessageId
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.parseMode, that.parseMode)
                && Objects.equals(this.entities, that.entities)
                && Objects.equals(this.richMessage, that.richMessage)
                && Objects.equals(this.linkPreviewOptions, that.linkPreviewOptions)
                && Objects.equals(this.replyMarkup, that.replyMarkup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.receiverUserId, this.ephemeralMessageId, this.text, this.parseMode, this.entities, this.richMessage, this.linkPreviewOptions, this.replyMarkup);
    }

    @Override
    public String toString() {
        return "EditEphemeralMessageText[chatId=" + this.chatId
                + ", receiverUserId=" + this.receiverUserId
                + ", ephemeralMessageId=" + this.ephemeralMessageId
                + ", text=" + this.text
                + ", parseMode=" + this.parseMode
                + ", entities=" + this.entities
                + ", richMessage=" + this.richMessage
                + ", linkPreviewOptions=" + this.linkPreviewOptions
                + ", replyMarkup=" + this.replyMarkup
                + "]";
    }
}
