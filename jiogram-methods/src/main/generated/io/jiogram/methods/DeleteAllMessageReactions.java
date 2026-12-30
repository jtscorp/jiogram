package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to remove up to 10000 recent reactions in a group or a supergroup chat added by a
 * given user or chat. The bot must have the 'can_delete_messages' administrator right in the chat.
 * Returns True on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#deleteallmessagereactions">deleteAllMessageReactions in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class DeleteAllMessageReactions implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("user_id")
    private final @Nullable Long userId;

    @JsonProperty("actor_chat_id")
    private final @Nullable Long actorChatId;

    /**
     * Creates a new {@code DeleteAllMessageReactions} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param userId Identifier of the user whose reactions will be removed, if the reactions were
     *     added by a user
     * @param actorChatId Identifier of the chat whose reactions will be removed, if the reactions
     *     were added by a chat
     */
    @JsonCreator
    public DeleteAllMessageReactions(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("user_id") @Nullable Long userId,
            @JsonProperty("actor_chat_id") @Nullable Long actorChatId) {
        this.chatId = chatId;
        this.userId = userId;
        this.actorChatId = actorChatId;
    }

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

    /**
     * Unique identifier for the target chat or username of the target supergroup in the format
     * &#64;username
     */
    public ChatId chatId() {
        return chatId;
    }

    /**
     * Identifier of the user whose reactions will be removed, if the reactions were added by a user
     */
    public @Nullable Long userId() {
        return userId;
    }

    /**
     * Identifier of the chat whose reactions will be removed, if the reactions were added by a chat
     */
    public @Nullable Long actorChatId() {
        return actorChatId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DeleteAllMessageReactions)) {
            return false;
        }
        DeleteAllMessageReactions that = (DeleteAllMessageReactions) o;
        return Objects.equals(this.chatId, that.chatId)
                && Objects.equals(this.userId, that.userId)
                && Objects.equals(this.actorChatId, that.actorChatId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.userId, this.actorChatId);
    }

    @Override
    public String toString() {
        return "DeleteAllMessageReactions[chatId=" + this.chatId
                + ", userId=" + this.userId
                + ", actorChatId=" + this.actorChatId
                + "]";
    }
}
