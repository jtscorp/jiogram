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
 * Use this method to remove a reaction from a message in a group or a supergroup chat. The bot must
 * have the 'can_delete_messages' administrator right in the chat. Returns True on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#deletemessagereaction">deleteMessageReaction in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class DeleteMessageReaction implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("message_id")
    private final long messageId;

    @JsonProperty("user_id")
    private final @Nullable Long userId;

    @JsonProperty("actor_chat_id")
    private final @Nullable Long actorChatId;

    /**
     * Creates a new {@code DeleteMessageReaction} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param messageId Identifier of the target message
     * @param userId Identifier of the user whose reaction will be removed, if the reaction was
     *     added by a user
     * @param actorChatId Identifier of the chat whose reaction will be removed, if the reaction was
     *     added by a chat
     */
    @JsonCreator
    public DeleteMessageReaction(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("message_id") long messageId,
            @JsonProperty("user_id") @Nullable Long userId,
            @JsonProperty("actor_chat_id") @Nullable Long actorChatId) {
        this.chatId = chatId;
        this.messageId = messageId;
        this.userId = userId;
        this.actorChatId = actorChatId;
    }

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

    /**
     * Unique identifier for the target chat or username of the target supergroup in the format
     * &#64;username
     */
    public ChatId chatId() {
        return chatId;
    }

    /**
     * Identifier of the target message
     */
    public long messageId() {
        return messageId;
    }

    /**
     * Identifier of the user whose reaction will be removed, if the reaction was added by a user
     */
    public @Nullable Long userId() {
        return userId;
    }

    /**
     * Identifier of the chat whose reaction will be removed, if the reaction was added by a chat
     */
    public @Nullable Long actorChatId() {
        return actorChatId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DeleteMessageReaction)) {
            return false;
        }
        DeleteMessageReaction that = (DeleteMessageReaction) o;
        return Objects.equals(this.chatId, that.chatId)
                && this.messageId == that.messageId
                && Objects.equals(this.userId, that.userId)
                && Objects.equals(this.actorChatId, that.actorChatId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.messageId, this.userId, this.actorChatId);
    }

    @Override
    public String toString() {
        return "DeleteMessageReaction[chatId=" + this.chatId
                + ", messageId=" + this.messageId
                + ", userId=" + this.userId
                + ", actorChatId=" + this.actorChatId
                + "]";
    }
}
