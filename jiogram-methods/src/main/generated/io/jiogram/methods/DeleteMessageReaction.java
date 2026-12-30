package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to remove a reaction from a message in a group or a supergroup chat. The bot must
 * have the 'can_delete_messages' administrator right in the chat. Returns True on success.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
 * @param messageId Identifier of the target message
 * @param userId Identifier of the user whose reaction will be removed, if the reaction was added by
 *     a user
 * @param actorChatId Identifier of the chat whose reaction will be removed, if the reaction was
 *     added by a chat
 * @see <a href="https://core.telegram.org/bots/api#deletemessagereaction">deleteMessageReaction in the Bot API</a>
 */
public record DeleteMessageReaction(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("message_id") long messageId,
    @JsonProperty("user_id") @Nullable Long userId,
    @JsonProperty("actor_chat_id") @Nullable Long actorChatId
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "deleteMessageReaction";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static DeleteMessageReaction of(ChatId chatId, long messageId) {
        return new DeleteMessageReaction(chatId, messageId, null, null);
    }

    public DeleteMessageReaction withChatId(ChatId chatId) {
        return new DeleteMessageReaction(chatId, messageId, userId, actorChatId);
    }

    public DeleteMessageReaction withMessageId(long messageId) {
        return new DeleteMessageReaction(chatId, messageId, userId, actorChatId);
    }

    public DeleteMessageReaction withUserId(@Nullable Long userId) {
        return new DeleteMessageReaction(chatId, messageId, userId, actorChatId);
    }

    public DeleteMessageReaction withActorChatId(@Nullable Long actorChatId) {
        return new DeleteMessageReaction(chatId, messageId, userId, actorChatId);
    }
}
