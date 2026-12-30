package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.InlineKeyboardMarkup;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit only the reply markup of an ephemeral message. Note that it is not
 * guaranteed that the user will receive the message edit event, especially if they are offline. On
 * success, True is returned.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
 * @param receiverUserId Identifier of the user who received the message
 * @param ephemeralMessageId Identifier of the ephemeral message to edit
 * @param replyMarkup A JSON-serialized object for an inline keyboard
 * @see <a href="https://core.telegram.org/bots/api#editephemeralmessagereplymarkup">editEphemeralMessageReplyMarkup in the Bot API</a>
 */
public record EditEphemeralMessageReplyMarkup(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("receiver_user_id") long receiverUserId,
    @JsonProperty("ephemeral_message_id") long ephemeralMessageId,
    @JsonProperty("reply_markup") @Nullable InlineKeyboardMarkup replyMarkup
) implements TelegramMethod<Boolean> {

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
}
