package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Chat;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object describes an update about a user stopping message generation.
 *
 * @see <a href="https://core.telegram.org/bots/api#messagegenerationstopped">MessageGenerationStopped in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class MessageGenerationStopped {

    @JsonProperty("chat")
    private final Chat chat;

    @JsonProperty("message_thread_id")
    private final @Nullable Long messageThreadId;

    @JsonProperty("draft_id")
    private final long draftId;

    /**
     * Creates a new {@code MessageGenerationStopped} instance.
     *
     * @param chat Chat in which the message is generated
     * @param messageThreadId Unique identifier of the message thread in which the message is
     *     generated
     * @param draftId Unique identifier of the message draft which was stopped
     */
    @JsonCreator
    public MessageGenerationStopped(
            @JsonProperty("chat") Chat chat,
            @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
            @JsonProperty("draft_id") long draftId) {
        this.chat = chat;
        this.messageThreadId = messageThreadId;
        this.draftId = draftId;
    }

    public static MessageGenerationStopped of(Chat chat, long draftId) {
        return new MessageGenerationStopped(chat, null, draftId);
    }

    /**
     * Chat in which the message is generated
     */
    public Chat chat() {
        return chat;
    }

    /**
     * Unique identifier of the message thread in which the message is generated
     */
    public @Nullable Long messageThreadId() {
        return messageThreadId;
    }

    /**
     * Unique identifier of the message draft which was stopped
     */
    public long draftId() {
        return draftId;
    }

    public MessageGenerationStopped withChat(Chat chat) {
        return new MessageGenerationStopped(chat, messageThreadId, draftId);
    }

    public MessageGenerationStopped withMessageThreadId(@Nullable Long messageThreadId) {
        return new MessageGenerationStopped(chat, messageThreadId, draftId);
    }

    public MessageGenerationStopped withDraftId(long draftId) {
        return new MessageGenerationStopped(chat, messageThreadId, draftId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MessageGenerationStopped)) {
            return false;
        }
        MessageGenerationStopped that = (MessageGenerationStopped) o;
        return Objects.equals(this.chat, that.chat)
                && Objects.equals(this.messageThreadId, that.messageThreadId)
                && this.draftId == that.draftId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chat, this.messageThreadId, this.draftId);
    }

    @Override
    public String toString() {
        return "MessageGenerationStopped[chat=" + this.chat
                + ", messageThreadId=" + this.messageThreadId
                + ", draftId=" + this.draftId
                + "]";
    }
}
