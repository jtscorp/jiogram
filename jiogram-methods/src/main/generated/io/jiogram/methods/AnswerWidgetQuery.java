package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to send an answer to a query from a widget. The query must be answered within 15
 * seconds. The answer is received only by the widget that sent the query and doesn't change data of
 * the widget; use editMessageWidgetData or editSharedWidgetData to change it. On success, True is
 * returned.
 *
 * @param widgetQueryId Unique identifier for the query to be answered
 * @param data Data to be returned to the widget, 0-1024 bytes
 * @see <a href="https://core.telegram.org/bots/api#answerwidgetquery">answerWidgetQuery in the Bot API</a>
 */
public record AnswerWidgetQuery(
    @JsonProperty("widget_query_id") String widgetQueryId,
    @JsonProperty("data") @Nullable String data
) implements TelegramMethod<Boolean> {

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

    public AnswerWidgetQuery withWidgetQueryId(String widgetQueryId) {
        return new AnswerWidgetQuery(widgetQueryId, data);
    }

    public AnswerWidgetQuery withData(@Nullable String data) {
        return new AnswerWidgetQuery(widgetQueryId, data);
    }
}
