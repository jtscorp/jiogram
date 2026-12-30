package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;

/**
 * Use this method to process a received chat join request query. Returns True on success.
 *
 * @param chatJoinRequestQueryId Unique identifier of the join request query
 * @param result Result of the query. Must be either 'approve' to allow the user to join the chat,
 *     'decline' to disallow the user to join the chat, or 'queue' to leave the decision to other
 *     administrators.
 * @see <a href="https://core.telegram.org/bots/api#answerchatjoinrequestquery">answerChatJoinRequestQuery in the Bot API</a>
 */
public record AnswerChatJoinRequestQuery(
    @JsonProperty("chat_join_request_query_id") String chatJoinRequestQueryId,
    @JsonProperty("result") String result
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "answerChatJoinRequestQuery";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public AnswerChatJoinRequestQuery withChatJoinRequestQueryId(String chatJoinRequestQueryId) {
        return new AnswerChatJoinRequestQuery(chatJoinRequestQueryId, result);
    }

    public AnswerChatJoinRequestQuery withResult(String result) {
        return new AnswerChatJoinRequestQuery(chatJoinRequestQueryId, result);
    }
}
