package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;

/**
 * Use this method to process a received chat join request query. Returns True on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#answerchatjoinrequestquery">answerChatJoinRequestQuery in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class AnswerChatJoinRequestQuery implements TelegramMethod<Boolean> {

    @JsonProperty("chat_join_request_query_id")
    private final String chatJoinRequestQueryId;

    @JsonProperty("result")
    private final String result;

    /**
     * Creates a new {@code AnswerChatJoinRequestQuery} instance.
     *
     * @param chatJoinRequestQueryId Unique identifier of the join request query
     * @param result Result of the query. Must be either 'approve' to allow the user to join the
     *     chat, 'decline' to disallow the user to join the chat, or 'queue' to leave the decision
     *     to other administrators.
     */
    @JsonCreator
    public AnswerChatJoinRequestQuery(
            @JsonProperty("chat_join_request_query_id") String chatJoinRequestQueryId,
            @JsonProperty("result") String result) {
        this.chatJoinRequestQueryId = chatJoinRequestQueryId;
        this.result = result;
    }

    @Override
    public String apiMethod() {
        return "answerChatJoinRequestQuery";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    /**
     * Unique identifier of the join request query
     */
    public String chatJoinRequestQueryId() {
        return chatJoinRequestQueryId;
    }

    /**
     * Result of the query. Must be either 'approve' to allow the user to join the chat, 'decline'
     * to disallow the user to join the chat, or 'queue' to leave the decision to other
     * administrators.
     */
    public String result() {
        return result;
    }

    public AnswerChatJoinRequestQuery withChatJoinRequestQueryId(String chatJoinRequestQueryId) {
        return new AnswerChatJoinRequestQuery(chatJoinRequestQueryId, result);
    }

    public AnswerChatJoinRequestQuery withResult(String result) {
        return new AnswerChatJoinRequestQuery(chatJoinRequestQueryId, result);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AnswerChatJoinRequestQuery)) {
            return false;
        }
        AnswerChatJoinRequestQuery that = (AnswerChatJoinRequestQuery) o;
        return Objects.equals(this.chatJoinRequestQueryId, that.chatJoinRequestQueryId)
                && Objects.equals(this.result, that.result);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatJoinRequestQueryId, this.result);
    }

    @Override
    public String toString() {
        return "AnswerChatJoinRequestQuery[chatJoinRequestQueryId=" + this.chatJoinRequestQueryId
                + ", result=" + this.result
                + "]";
    }
}
