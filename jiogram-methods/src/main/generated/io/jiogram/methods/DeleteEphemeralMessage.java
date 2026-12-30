package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;

/**
 * Use this method to delete an ephemeral message. Note that it is not guaranteed that the user will
 * receive the message deletion event, especially if they are offline. Returns True on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#deleteephemeralmessage">deleteEphemeralMessage in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class DeleteEphemeralMessage implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("receiver_user_id")
    private final long receiverUserId;

    @JsonProperty("ephemeral_message_id")
    private final long ephemeralMessageId;

    /**
     * Creates a new {@code DeleteEphemeralMessage} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param receiverUserId Identifier of the user who received the message
     * @param ephemeralMessageId Identifier of the ephemeral message to delete
     */
    @JsonCreator
    public DeleteEphemeralMessage(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("receiver_user_id") long receiverUserId,
            @JsonProperty("ephemeral_message_id") long ephemeralMessageId) {
        this.chatId = chatId;
        this.receiverUserId = receiverUserId;
        this.ephemeralMessageId = ephemeralMessageId;
    }

    @Override
    public String apiMethod() {
        return "deleteEphemeralMessage";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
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
     * Identifier of the ephemeral message to delete
     */
    public long ephemeralMessageId() {
        return ephemeralMessageId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DeleteEphemeralMessage)) {
            return false;
        }
        DeleteEphemeralMessage that = (DeleteEphemeralMessage) o;
        return Objects.equals(this.chatId, that.chatId)
                && this.receiverUserId == that.receiverUserId
                && this.ephemeralMessageId == that.ephemeralMessageId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.receiverUserId, this.ephemeralMessageId);
    }

    @Override
    public String toString() {
        return "DeleteEphemeralMessage[chatId=" + this.chatId
                + ", receiverUserId=" + this.receiverUserId
                + ", ephemeralMessageId=" + this.ephemeralMessageId
                + "]";
    }
}
