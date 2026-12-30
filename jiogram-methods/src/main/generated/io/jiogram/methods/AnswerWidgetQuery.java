package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to send an answer to a query from a widget. The query must be answered within 15
 * seconds. The answer is received only by the widget that sent the query and doesn't change data of
 * the widget; use editMessageWidgetData or editSharedWidgetData to change it. On success, True is
 * returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#answerwidgetquery">answerWidgetQuery in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class AnswerWidgetQuery implements TelegramMethod<Boolean> {

    @JsonProperty("widget_query_id")
    private final String widgetQueryId;

    @JsonProperty("data")
    private final @Nullable String data;

    /**
     * Creates a new {@code AnswerWidgetQuery} instance.
     *
     * @param widgetQueryId Unique identifier for the query to be answered
     * @param data Data to be returned to the widget, 0-1024 bytes
     */
    @JsonCreator
    public AnswerWidgetQuery(
            @JsonProperty("widget_query_id") String widgetQueryId,
            @JsonProperty("data") @Nullable String data) {
        this.widgetQueryId = widgetQueryId;
        this.data = data;
    }

    @Override
    public String apiMethod() {
        return "answerWidgetQuery";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static AnswerWidgetQuery of(String widgetQueryId) {
        return new AnswerWidgetQuery(widgetQueryId, null);
    }

    /**
     * Unique identifier for the query to be answered
     */
    public String widgetQueryId() {
        return widgetQueryId;
    }

    /**
     * Data to be returned to the widget, 0-1024 bytes
     */
    public @Nullable String data() {
        return data;
    }

    public AnswerWidgetQuery withWidgetQueryId(String widgetQueryId) {
        return new AnswerWidgetQuery(widgetQueryId, data);
    }

    public AnswerWidgetQuery withData(@Nullable String data) {
        return new AnswerWidgetQuery(widgetQueryId, data);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AnswerWidgetQuery)) {
            return false;
        }
        AnswerWidgetQuery that = (AnswerWidgetQuery) o;
        return Objects.equals(this.widgetQueryId, that.widgetQueryId)
                && Objects.equals(this.data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.widgetQueryId, this.data);
    }

    @Override
    public String toString() {
        return "AnswerWidgetQuery[widgetQueryId=" + this.widgetQueryId
                + ", data=" + this.data
                + "]";
    }
}
