package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.TelegramMethod;

/**
 * Use this method to delete an ephemeral message. Note that it is not guaranteed that the user will
 * receive the message deletion event, especially if they are offline. Returns True on success.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
 * @param receiverUserId Identifier of the user who received the message
 * @param ephemeralMessageId Identifier of the ephemeral message to delete
 * @see <a href="https://core.telegram.org/bots/api#deleteephemeralmessage">deleteEphemeralMessage in the Bot API</a>
 */
public record DeleteEphemeralMessage(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("receiver_user_id") long receiverUserId,
    @JsonProperty("ephemeral_message_id") long ephemeralMessageId
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "deleteEphemeralMessage";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public DeleteEphemeralMessage withChatId(ChatId chatId) {
        return new DeleteEphemeralMessage(chatId, receiverUserId, ephemeralMessageId);
    }

    public DeleteEphemeralMessage withReceiverUserId(long receiverUserId) {
        return new DeleteEphemeralMessage(chatId, receiverUserId, ephemeralMessageId);
    }

    public DeleteEphemeralMessage withEphemeralMessageId(long ephemeralMessageId) {
        return new DeleteEphemeralMessage(chatId, receiverUserId, ephemeralMessageId);
    }
}
