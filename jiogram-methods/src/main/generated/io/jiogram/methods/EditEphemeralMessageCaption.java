package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.InlineKeyboardMarkup;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit the caption of an ephemeral message. Note that it is not guaranteed that
 * the user will receive the message edit event, especially if they are offline. On success, True is
 * returned.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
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
 * @see <a href="https://core.telegram.org/bots/api#editephemeralmessagecaption">editEphemeralMessageCaption in the Bot API</a>
 */
public record EditEphemeralMessageCaption(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("receiver_user_id") long receiverUserId,
    @JsonProperty("ephemeral_message_id") long ephemeralMessageId,
    @JsonProperty("caption") @Nullable String caption,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
    @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
    @JsonProperty("reply_markup") @Nullable InlineKeyboardMarkup replyMarkup
) implements TelegramMethod<Boolean> {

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
}
