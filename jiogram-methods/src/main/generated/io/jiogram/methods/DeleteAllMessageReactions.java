package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to remove up to 10000 recent reactions in a group or a supergroup chat added by a
 * given user or chat. The bot must have the 'can_delete_messages' administrator right in the chat.
 * Returns True on success.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
 * @param userId Identifier of the user whose reactions will be removed, if the reactions were added
 *     by a user
 * @param actorChatId Identifier of the chat whose reactions will be removed, if the reactions were
 *     added by a chat
 * @see <a href="https://core.telegram.org/bots/api#deleteallmessagereactions">deleteAllMessageReactions in the Bot API</a>
 */
public record DeleteAllMessageReactions(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("user_id") @Nullable Long userId,
    @JsonProperty("actor_chat_id") @Nullable Long actorChatId
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "deleteAllMessageReactions";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static DeleteAllMessageReactions of(ChatId chatId) {
        return new DeleteAllMessageReactions(chatId, null, null);
    }

    public DeleteAllMessageReactions withChatId(ChatId chatId) {
        return new DeleteAllMessageReactions(chatId, userId, actorChatId);
    }

    public DeleteAllMessageReactions withUserId(@Nullable Long userId) {
        return new DeleteAllMessageReactions(chatId, userId, actorChatId);
    }

    public DeleteAllMessageReactions withActorChatId(@Nullable Long actorChatId) {
        return new DeleteAllMessageReactions(chatId, userId, actorChatId);
    }
}
