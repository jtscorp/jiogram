package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.User;
import io.jiogram.types.WidgetQueryType;
import java.util.Objects;

/**
 * This object represents an incoming query from a forwarded message with a shared widget created by
 * the bot. Use answerWidgetQuery to answer the query. Each user can send at most 5 queries per 5
 * seconds to the bot from all its widgets.
 *
 * @see <a href="https://core.telegram.org/bots/api#sharedwidgetquery">SharedWidgetQuery in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SharedWidgetQuery {

    @JsonProperty("id")
    private final String id;

    @JsonProperty("from")
    private final User from;

    @JsonProperty("type")
    private final WidgetQueryType type;

    @JsonProperty("data")
    private final String data;

    @JsonProperty("widget_id")
    private final String widgetId;

    /**
     * Creates a new {@code SharedWidgetQuery} instance.
     *
     * @param id Unique identifier for this query
     * @param from Sender
     * @param type Type of the query
     * @param data Data of the query, 1-64 bytes
     * @param widgetId Unique identifier of the shared widget, which sent the query
     */
    @JsonCreator
    public SharedWidgetQuery(
            @JsonProperty("id") String id,
            @JsonProperty("from") User from,
            @JsonProperty("type") WidgetQueryType type,
            @JsonProperty("data") String data,
            @JsonProperty("widget_id") String widgetId) {
        this.id = id;
        this.from = from;
        this.type = type;
        this.data = data;
        this.widgetId = widgetId;
    }

    /**
     * Unique identifier for this query
     */
    public String id() {
        return id;
    }

    /**
     * Sender
     */
    public User from() {
        return from;
    }

    /**
     * Type of the query
     */
    public WidgetQueryType type() {
        return type;
    }

    /**
     * Data of the query, 1-64 bytes
     */
    public String data() {
        return data;
    }

    /**
     * Unique identifier of the shared widget, which sent the query
     */
    public String widgetId() {
        return widgetId;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SharedWidgetQuery)) {
            return false;
        }
        SharedWidgetQuery that = (SharedWidgetQuery) o;
        return Objects.equals(this.id, that.id)
                && Objects.equals(this.from, that.from)
                && Objects.equals(this.type, that.type)
                && Objects.equals(this.data, that.data)
                && Objects.equals(this.widgetId, that.widgetId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.from, this.type, this.data, this.widgetId);
    }

    @Override
    public String toString() {
        return "SharedWidgetQuery[id=" + this.id
                + ", from=" + this.from
                + ", type=" + this.type
                + ", data=" + this.data
                + ", widgetId=" + this.widgetId
                + "]";
    }
}
