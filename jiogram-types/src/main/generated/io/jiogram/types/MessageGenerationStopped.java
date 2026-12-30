package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Chat;
import org.jspecify.annotations.Nullable;

/**
 * This object describes an update about a user stopping message generation.
 *
 * @param chat Chat in which the message is generated
 * @param messageThreadId Unique identifier of the message thread in which the message is generated
 * @param draftId Unique identifier of the message draft which was stopped
 * @see <a href="https://core.telegram.org/bots/api#messagegenerationstopped">MessageGenerationStopped in the Bot API</a>
 */
public record MessageGenerationStopped(
    @JsonProperty("chat") Chat chat,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("draft_id") long draftId
) {

    public static MessageGenerationStopped of(Chat chat, long draftId) {
        return new MessageGenerationStopped(chat, null, draftId);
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
}
