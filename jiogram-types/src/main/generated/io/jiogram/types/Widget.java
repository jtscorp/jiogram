package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object describes an HTML widget.
 *
 * @see <a href="https://core.telegram.org/bots/api#widget">Widget in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class Widget {

    @JsonProperty("id")
    private final @Nullable String id;

    @JsonProperty("width")
    private final @Nullable Long width;

    @JsonProperty("height")
    private final @Nullable Long height;

    @JsonProperty("html")
    private final String html;

    @JsonProperty("public_data")
    private final @Nullable String publicData;

    @JsonProperty("chat_data")
    private final @Nullable String chatData;

    /**
     * Creates a new {@code Widget} instance.
     *
     * @param id Unique identifier of the shared widget, which can be used to send the widget again
     *     using the method sendSharedWidget; omitted if the widget isn't shared
     * @param width Width of the widget in logical pixels; omitted if the widget must occupy the
     *     whole width of the message bubble
     * @param height Height of the widget in logical pixels; omitted if the height of the widget
     *     isn't fixed
     * @param html HTML code of the widget
     * @param publicData Public data of the widget, which is available wherever the widget is shown.
     *     All messages with a shared widget have the same public data.
     * @param chatData Data of the widget, which is specific to the message
     */
    @JsonCreator
    public Widget(
            @JsonProperty("id") @Nullable String id,
            @JsonProperty("width") @Nullable Long width,
            @JsonProperty("height") @Nullable Long height,
            @JsonProperty("html") String html,
            @JsonProperty("public_data") @Nullable String publicData,
            @JsonProperty("chat_data") @Nullable String chatData) {
        this.id = id;
        this.width = width;
        this.height = height;
        this.html = html;
        this.publicData = publicData;
        this.chatData = chatData;
    }

    public static Widget of(String html) {
        return new Widget(null, null, null, html, null, null);
    }

    /**
     * Unique identifier of the shared widget, which can be used to send the widget again using the
     * method sendSharedWidget; omitted if the widget isn't shared
     */
    public @Nullable String id() {
        return id;
    }

    /**
     * Width of the widget in logical pixels; omitted if the widget must occupy the whole width of
     * the message bubble
     */
    public @Nullable Long width() {
        return width;
    }

    /**
     * Height of the widget in logical pixels; omitted if the height of the widget isn't fixed
     */
    public @Nullable Long height() {
        return height;
    }

    /**
     * HTML code of the widget
     */
    public String html() {
        return html;
    }

    /**
     * Public data of the widget, which is available wherever the widget is shown. All messages with
     * a shared widget have the same public data.
     */
    public @Nullable String publicData() {
        return publicData;
    }

    /**
     * Data of the widget, which is specific to the message
     */
    public @Nullable String chatData() {
        return chatData;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Widget)) {
            return false;
        }
        Widget that = (Widget) o;
        return Objects.equals(this.id, that.id)
                && Objects.equals(this.width, that.width)
                && Objects.equals(this.height, that.height)
                && Objects.equals(this.html, that.html)
                && Objects.equals(this.publicData, that.publicData)
                && Objects.equals(this.chatData, that.chatData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.width, this.height, this.html, this.publicData, this.chatData);
    }

    @Override
    public String toString() {
        return "Widget[id=" + this.id
                + ", width=" + this.width
                + ", height=" + this.height
                + ", html=" + this.html
                + ", publicData=" + this.publicData
                + ", chatData=" + this.chatData
                + "]";
    }
}
