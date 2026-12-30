package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit public data of a shared widget created by the bot. A shared widget can be
 * edited at most once per second. On success, True is returned.
 *
 * @param widgetId Unique identifier of the shared widget
 * @param publicData New public data of the widget, 0-1024 bytes; pass an empty string to remove the
 *     public data
 * @param cacheTime The maximum amount of time in seconds that the public data of the widget may be
 *     cached client-side; 5-3600. If omitted, then the current value is kept, which is 30 by
 *     default.
 * @see <a href="https://core.telegram.org/bots/api#editsharedwidgetdata">editSharedWidgetData in the Bot API</a>
 */
public record EditSharedWidgetData(
    @JsonProperty("widget_id") String widgetId,
    @JsonProperty("public_data") String publicData,
    @JsonProperty("cache_time") @Nullable Long cacheTime
) implements TelegramMethod<Boolean> {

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

    public EditSharedWidgetData withWidgetId(String widgetId) {
        return new EditSharedWidgetData(widgetId, publicData, cacheTime);
    }

    public EditSharedWidgetData withPublicData(String publicData) {
        return new EditSharedWidgetData(widgetId, publicData, cacheTime);
    }

    public EditSharedWidgetData withCacheTime(@Nullable Long cacheTime) {
        return new EditSharedWidgetData(widgetId, publicData, cacheTime);
    }
}
