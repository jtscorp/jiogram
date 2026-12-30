package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit public data of a shared widget created by the bot. A shared widget can be
 * edited at most once per second. On success, True is returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#editsharedwidgetdata">editSharedWidgetData in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EditSharedWidgetData implements TelegramMethod<Boolean> {

    @JsonProperty("widget_id")
    private final String widgetId;

    @JsonProperty("public_data")
    private final String publicData;

    @JsonProperty("cache_time")
    private final @Nullable Long cacheTime;

    /**
     * Creates a new {@code EditSharedWidgetData} instance.
     *
     * @param widgetId Unique identifier of the shared widget
     * @param publicData New public data of the widget, 0-1024 bytes; pass an empty string to remove
     *     the public data
     * @param cacheTime The maximum amount of time in seconds that the public data of the widget may
     *     be cached client-side; 5-3600. If omitted, then the current value is kept, which is 30 by
     *     default.
     */
    @JsonCreator
    public EditSharedWidgetData(
            @JsonProperty("widget_id") String widgetId,
            @JsonProperty("public_data") String publicData,
            @JsonProperty("cache_time") @Nullable Long cacheTime) {
        this.widgetId = widgetId;
        this.publicData = publicData;
        this.cacheTime = cacheTime;
    }

    @Override
    public String apiMethod() {
        return "editSharedWidgetData";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static EditSharedWidgetData of(String widgetId, String publicData) {
        return new EditSharedWidgetData(widgetId, publicData, null);
    }

    /**
     * Unique identifier of the shared widget
     */
    public String widgetId() {
        return widgetId;
    }

    /**
     * New public data of the widget, 0-1024 bytes; pass an empty string to remove the public data
     */
    public String publicData() {
        return publicData;
    }

    /**
     * The maximum amount of time in seconds that the public data of the widget may be cached
     * client-side; 5-3600. If omitted, then the current value is kept, which is 30 by default.
     */
    public @Nullable Long cacheTime() {
        return cacheTime;
    }

    public EditSharedWidgetData withWidgetId(String widgetId) {
        return new EditSharedWidgetData(widgetId, publicData, cacheTime);
    }

    public EditSharedWidgetData withPublicData(String publicData) {
        return new EditSharedWidgetData(widgetId, publicData, cacheTime);
    }

    public EditSharedWidgetData withCacheTime(@Nullable Long cacheTime) {
        return new EditSharedWidgetData(widgetId, publicData, cacheTime);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EditSharedWidgetData)) {
            return false;
        }
        EditSharedWidgetData that = (EditSharedWidgetData) o;
        return Objects.equals(this.widgetId, that.widgetId)
                && Objects.equals(this.publicData, that.publicData)
                && Objects.equals(this.cacheTime, that.cacheTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.widgetId, this.publicData, this.cacheTime);
    }

    @Override
    public String toString() {
        return "EditSharedWidgetData[widgetId=" + this.widgetId
                + ", publicData=" + this.publicData
                + ", cacheTime=" + this.cacheTime
                + "]";
    }
}
