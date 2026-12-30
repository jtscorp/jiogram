package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * This object describes an HTML widget.
 *
 * @param id Unique identifier of the shared widget, which can be used to send the widget again
 *     using the method sendSharedWidget; omitted if the widget isn't shared
 * @param width Width of the widget in logical pixels; omitted if the widget must occupy the whole
 *     width of the message bubble
 * @param height Height of the widget in logical pixels; omitted if the height of the widget isn't
 *     fixed
 * @param html HTML code of the widget
 * @param publicData Public data of the widget, which is available wherever the widget is shown. All
 *     messages with a shared widget have the same public data.
 * @param chatData Data of the widget, which is specific to the message
 * @see <a href="https://core.telegram.org/bots/api#widget">Widget in the Bot API</a>
 */
public record Widget(
    @JsonProperty("id") @Nullable String id,
    @JsonProperty("width") @Nullable Long width,
    @JsonProperty("height") @Nullable Long height,
    @JsonProperty("html") String html,
    @JsonProperty("public_data") @Nullable String publicData,
    @JsonProperty("chat_data") @Nullable String chatData
) {

    public static Widget of(String html) {
        return new Widget(null, null, null, html, null, null);
    }

    public Widget withId(@Nullable String id) {
        return new Widget(id, width, height, html, publicData, chatData);
    }

    public Widget withWidth(@Nullable Long width) {
        return new Widget(id, width, height, html, publicData, chatData);
    }

    public Widget withHeight(@Nullable Long height) {
        return new Widget(id, width, height, html, publicData, chatData);
    }

    public Widget withHtml(String html) {
        return new Widget(id, width, height, html, publicData, chatData);
    }

    public Widget withPublicData(@Nullable String publicData) {
        return new Widget(id, width, height, html, publicData, chatData);
    }

    public Widget withChatData(@Nullable String chatData) {
        return new Widget(id, width, height, html, publicData, chatData);
    }
}
