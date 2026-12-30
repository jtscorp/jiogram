package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InlineQueryResult;
import io.jiogram.types.SentGuestMessage;
import io.jiogram.types.TelegramMethod;

/**
 * Use this method to reply to a received guest message. On success, a SentGuestMessage object is
 * returned.
 *
 * @param guestQueryId Unique identifier for the query to be answered
 * @param result A JSON-serialized object describing the message to be sent
 * @see <a href="https://core.telegram.org/bots/api#answerguestquery">answerGuestQuery in the Bot API</a>
 */
public record AnswerGuestQuery(
    @JsonProperty("guest_query_id") String guestQueryId,
    @JsonProperty("result") InlineQueryResult result
) implements TelegramMethod<SentGuestMessage> {

    @Override
    public String apiMethod() {
        return "answerGuestQuery";
    }

    @Override
    public String apiReturnType() {
        return "SentGuestMessage";
    }

    public AnswerGuestQuery withGuestQueryId(String guestQueryId) {
        return new AnswerGuestQuery(guestQueryId, result);
    }

    public AnswerGuestQuery withResult(InlineQueryResult result) {
        return new AnswerGuestQuery(guestQueryId, result);
    }
}
