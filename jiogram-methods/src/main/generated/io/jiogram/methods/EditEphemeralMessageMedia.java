package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.InlineKeyboardMarkup;
import io.jiogram.types.InputMedia;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit the media of an ephemeral message. Note that it is not guaranteed that
 * the user will receive the message edit event, especially if they are offline. On success, True is
 * returned.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
 * @param receiverUserId Identifier of the user who received the message
 * @param ephemeralMessageId Identifier of the ephemeral message to edit
 * @param media A JSON-serialized object for the new media content of the message
 * @param replyMarkup A JSON-serialized object for an inline keyboard
 * @see <a href="https://core.telegram.org/bots/api#editephemeralmessagemedia">editEphemeralMessageMedia in the Bot API</a>
 */
public record EditEphemeralMessageMedia(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("receiver_user_id") long receiverUserId,
    @JsonProperty("ephemeral_message_id") long ephemeralMessageId,
    @JsonProperty("media") InputMedia media,
    @JsonProperty("reply_markup") @Nullable InlineKeyboardMarkup replyMarkup
) implements TelegramMethod<Boolean> {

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
}
