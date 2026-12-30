package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.InlineKeyboardMarkup;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit the caption of an ephemeral message. Note that it is not guaranteed that
 * the user will receive the message edit event, especially if they are offline. On success, True is
 * returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#editephemeralmessagecaption">editEphemeralMessageCaption in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EditEphemeralMessageCaption implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("receiver_user_id")
    private final long receiverUserId;

    @JsonProperty("ephemeral_message_id")
    private final long ephemeralMessageId;

    @JsonProperty("caption")
    private final @Nullable String caption;

    @JsonProperty("parse_mode")
    private final @Nullable ParseMode parseMode;

    @JsonProperty("caption_entities")
    private final @Nullable List<MessageEntity> captionEntities;

    @JsonProperty("show_caption_above_media")
    private final @Nullable Boolean showCaptionAboveMedia;

    @JsonProperty("reply_markup")
    private final @Nullable InlineKeyboardMarkup replyMarkup;

    /**
     * Creates a new {@code EditEphemeralMessageCaption} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param receiverUserId Identifier of the user who received the message
     * @param ephemeralMessageId Identifier of the ephemeral message to edit
     * @param caption New caption of the message, 0-1024 characters after entities parsing
     * @param parseMode Mode for parsing entities in the message caption. See formatting options for
     *     more details.
     * @param captionEntities A JSON-serialized list of special entities that appear in the caption,
     *     which can be specified instead of parse_mode
     * @param showCaptionAboveMedia Pass True if the caption must be shown above the message media.
     *     Supported only for animation, photo and video messages.
     * @param replyMarkup A JSON-serialized object for an inline keyboard
     */
    @JsonCreator
    public EditEphemeralMessageCaption(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("receiver_user_id") long receiverUserId,
            @JsonProperty("ephemeral_message_id") long ephemeralMessageId,
            @JsonProperty("caption") @Nullable String caption,
            @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
            @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
            @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
            @JsonProperty("reply_markup") @Nullable InlineKeyboardMarkup replyMarkup) {
        this.chatId = chatId;
        this.receiverUserId = receiverUserId;
        this.ephemeralMessageId = ephemeralMessageId;
        this.caption = caption;
        this.parseMode = parseMode;
        this.captionEntities = captionEntities;
        this.showCaptionAboveMedia = showCaptionAboveMedia;
        this.replyMarkup = replyMarkup;
    }

    @Override
    public String apiMethod() {
        return "editEphemeralMessageCaption";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static EditEphemeralMessageCaption of(ChatId chatId, long receiverUserId, long ephemeralMessageId) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, null, null, null, null, null);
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
     * New caption of the message, 0-1024 characters after entities parsing
     */
    public @Nullable String caption() {
        return caption;
    }

    /**
     * Mode for parsing entities in the message caption. See formatting options for more details.
     */
    public @Nullable ParseMode parseMode() {
        return parseMode;
    }

    /**
     * A JSON-serialized list of special entities that appear in the caption, which can be specified
     * instead of parse_mode
     */
    public @Nullable List<MessageEntity> captionEntities() {
        return captionEntities;
    }

    /**
     * Pass True if the caption must be shown above the message media. Supported only for animation,
     * photo and video messages.
     */
    public @Nullable Boolean showCaptionAboveMedia() {
        return showCaptionAboveMedia;
    }

    /**
     * A JSON-serialized object for an inline keyboard
     */
    public @Nullable InlineKeyboardMarkup replyMarkup() {
        return replyMarkup;
    }

    public EditEphemeralMessageCaption withChatId(ChatId chatId) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, caption, parseMode, captionEntities, showCaptionAboveMedia, replyMarkup);
    }

    public EditEphemeralMessageCaption withReceiverUserId(long receiverUserId) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, caption, parseMode, captionEntities, showCaptionAboveMedia, replyMarkup);
    }

    public EditEphemeralMessageCaption withEphemeralMessageId(long ephemeralMessageId) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, caption, parseMode, captionEntities, showCaptionAboveMedia, replyMarkup);
    }

    public EditEphemeralMessageCaption withCaption(@Nullable String caption) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, caption, parseMode, captionEntities, showCaptionAboveMedia, replyMarkup);
    }

    public EditEphemeralMessageCaption withParseMode(@Nullable ParseMode parseMode) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, caption, parseMode, captionEntities, showCaptionAboveMedia, replyMarkup);
    }

    public EditEphemeralMessageCaption withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, caption, parseMode, captionEntities, showCaptionAboveMedia, replyMarkup);
    }

    public EditEphemeralMessageCaption withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, caption, parseMode, captionEntities, showCaptionAboveMedia, replyMarkup);
    }

    public EditEphemeralMessageCaption withReplyMarkup(@Nullable InlineKeyboardMarkup replyMarkup) {
        return new EditEphemeralMessageCaption(chatId, receiverUserId, ephemeralMessageId, caption, parseMode, captionEntities, showCaptionAboveMedia, replyMarkup);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EditEphemeralMessageCaption)) {
            return false;
        }
        EditEphemeralMessageCaption that = (EditEphemeralMessageCaption) o;
        return Objects.equals(this.chatId, that.chatId)
                && this.receiverUserId == that.receiverUserId
                && this.ephemeralMessageId == that.ephemeralMessageId
                && Objects.equals(this.caption, that.caption)
                && Objects.equals(this.parseMode, that.parseMode)
                && Objects.equals(this.captionEntities, that.captionEntities)
                && Objects.equals(this.showCaptionAboveMedia, that.showCaptionAboveMedia)
                && Objects.equals(this.replyMarkup, that.replyMarkup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.receiverUserId, this.ephemeralMessageId, this.caption, this.parseMode, this.captionEntities, this.showCaptionAboveMedia, this.replyMarkup);
    }

    @Override
    public String toString() {
        return "EditEphemeralMessageCaption[chatId=" + this.chatId
                + ", receiverUserId=" + this.receiverUserId
                + ", ephemeralMessageId=" + this.ephemeralMessageId
                + ", caption=" + this.caption
                + ", parseMode=" + this.parseMode
                + ", captionEntities=" + this.captionEntities
                + ", showCaptionAboveMedia=" + this.showCaptionAboveMedia
                + ", replyMarkup=" + this.replyMarkup
                + "]";
    }
}
