package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InlineQueryResult;
import io.jiogram.types.SentGuestMessage;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;

/**
 * Use this method to reply to a received guest message. On success, a SentGuestMessage object is
 * returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#answerguestquery">answerGuestQuery in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class AnswerGuestQuery implements TelegramMethod<SentGuestMessage> {

    @JsonProperty("guest_query_id")
    private final String guestQueryId;

    @JsonProperty("result")
    private final InlineQueryResult result;

    /**
     * Creates a new {@code AnswerGuestQuery} instance.
     *
     * @param guestQueryId Unique identifier for the query to be answered
     * @param result A JSON-serialized object describing the message to be sent
     */
    @JsonCreator
    public AnswerGuestQuery(
            @JsonProperty("guest_query_id") String guestQueryId,
            @JsonProperty("result") InlineQueryResult result) {
        this.guestQueryId = guestQueryId;
        this.result = result;
    }

    @Override
    public String apiMethod() {
        return "answerGuestQuery";
    }

    @Override
    public String apiReturnType() {
        return "SentGuestMessage";
    }

    /**
     * Unique identifier for the query to be answered
     */
    public String guestQueryId() {
        return guestQueryId;
    }

    /**
     * A JSON-serialized object describing the message to be sent
     */
    public InlineQueryResult result() {
        return result;
    }

    public AnswerGuestQuery withGuestQueryId(String guestQueryId) {
        return new AnswerGuestQuery(guestQueryId, result);
    }

    public AnswerGuestQuery withResult(InlineQueryResult result) {
        return new AnswerGuestQuery(guestQueryId, result);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AnswerGuestQuery)) {
            return false;
        }
        AnswerGuestQuery that = (AnswerGuestQuery) o;
        return Objects.equals(this.guestQueryId, that.guestQueryId)
                && Objects.equals(this.result, that.result);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.guestQueryId, this.result);
    }

    @Override
    public String toString() {
        return "AnswerGuestQuery[guestQueryId=" + this.guestQueryId
                + ", result=" + this.result
                + "]";
    }
}
