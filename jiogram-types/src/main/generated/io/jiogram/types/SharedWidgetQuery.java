package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.User;
import io.jiogram.types.WidgetQueryType;

/**
 * This object represents an incoming query from a forwarded message with a shared widget created by
 * the bot. Use answerWidgetQuery to answer the query. Each user can send at most 5 queries per 5
 * seconds to the bot from all its widgets.
 *
 * @param id Unique identifier for this query
 * @param from Sender
 * @param type Type of the query
 * @param data Data of the query, 1-64 bytes
 * @param widgetId Unique identifier of the shared widget, which sent the query
 * @see <a href="https://core.telegram.org/bots/api#sharedwidgetquery">SharedWidgetQuery in the Bot API</a>
 */
public record SharedWidgetQuery(
    @JsonProperty("id") String id,
    @JsonProperty("from") User from,
    @JsonProperty("type") WidgetQueryType type,
    @JsonProperty("data") String data,
    @JsonProperty("widget_id") String widgetId
) {

    public SharedWidgetQuery withId(String id) {
        return new SharedWidgetQuery(id, from, type, data, widgetId);
    }

    public SharedWidgetQuery withFrom(User from) {
        return new SharedWidgetQuery(id, from, type, data, widgetId);
    }

    public SharedWidgetQuery withType(WidgetQueryType type) {
        return new SharedWidgetQuery(id, from, type, data, widgetId);
    }

    public SharedWidgetQuery withData(String data) {
        return new SharedWidgetQuery(id, from, type, data, widgetId);
    }

    public SharedWidgetQuery withWidgetId(String widgetId) {
        return new SharedWidgetQuery(id, from, type, data, widgetId);
    }
}
