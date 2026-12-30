package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Represents the content of a message with an HTML widget to be sent as the result of an inline
 * query. Currently, widgets can't be sent in response to inline queries in the production
 * environment.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputwidgetmessagecontent">InputWidgetMessageContent in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputWidgetMessageContent implements InputMessageContent {

    @JsonProperty("html")
    private final String html;

    @JsonProperty("width")
    private final @Nullable Long width;

    @JsonProperty("height")
    private final @Nullable Long height;

    @JsonProperty("public_data")
    private final @Nullable String publicData;

    @JsonProperty("chat_data")
    private final @Nullable String chatData;

    @JsonProperty("caption")
    private final @Nullable String caption;

    @JsonProperty("parse_mode")
    private final @Nullable ParseMode parseMode;

    @JsonProperty("caption_entities")
    private final @Nullable List<MessageEntity> captionEntities;

    @JsonProperty("show_caption_above_media")
    private final @Nullable Boolean showCaptionAboveMedia;

    @JsonProperty("allow_queries")
    private final @Nullable Boolean allowQueries;

    @JsonProperty("is_shared")
    private final @Nullable Boolean isShared;

    /**
     * Creates a new {@code InputWidgetMessageContent} instance.
     *
     * @param html HTML code of the widget, 1-32768 bytes. The code must not exceed 4096 bytes when
     *     compressed by zlib with the maximum compression level.
     * @param width Width of the widget in logical pixels; omit if the widget must occupy the whole
     *     width of the message bubble. The width is clamped by the app to the range from 200 to the
     *     maximum width of the message bubble.
     * @param height Height of the widget in logical pixels; omit if the height of the widget isn't
     *     fixed. The height is clamped by the app to the range 50-600.
     * @param publicData Public data of the widget, 0-1024 bytes, which will be available wherever
     *     the widget is shown. If the widget is shared, then all messages with it will have the
     *     same public data.
     * @param chatData Data of the widget, which is specific to the message, 0-1024 bytes
     * @param caption Widget caption, 0-1024 characters after entities parsing
     * @param parseMode Mode for parsing entities in the widget caption. See formatting options for
     *     more details.
     * @param captionEntities List of special entities that appear in the caption, which can be
     *     specified instead of parse_mode
     * @param showCaptionAboveMedia Pass True if the caption must be shown above the widget
     * @param allowQueries Pass True to allow the widget to send queries to the bot
     * @param isShared Pass True to create a shared widget. Each message sent from the result
     *     creates a separate shared widget, whose identifier is received by the bot only in the
     *     field widget_id of queries from the widget. To send an existing shared widget in response
     *     to an inline query, use InputSharedWidgetMessageContent instead.
     */
    @JsonCreator
    public InputWidgetMessageContent(
            @JsonProperty("html") String html,
            @JsonProperty("width") @Nullable Long width,
            @JsonProperty("height") @Nullable Long height,
            @JsonProperty("public_data") @Nullable String publicData,
            @JsonProperty("chat_data") @Nullable String chatData,
            @JsonProperty("caption") @Nullable String caption,
            @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
            @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
            @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
            @JsonProperty("allow_queries") @Nullable Boolean allowQueries,
            @JsonProperty("is_shared") @Nullable Boolean isShared) {
        this.html = html;
        this.width = width;
        this.height = height;
        this.publicData = publicData;
        this.chatData = chatData;
        this.caption = caption;
        this.parseMode = parseMode;
        this.captionEntities = captionEntities;
        this.showCaptionAboveMedia = showCaptionAboveMedia;
        this.allowQueries = allowQueries;
        this.isShared = isShared;
    }

    public static InputWidgetMessageContent of(String html) {
        return new InputWidgetMessageContent(html, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * HTML code of the widget, 1-32768 bytes. The code must not exceed 4096 bytes when compressed
     * by zlib with the maximum compression level.
     */
    public String html() {
        return html;
    }

    /**
     * Width of the widget in logical pixels; omit if the widget must occupy the whole width of the
     * message bubble. The width is clamped by the app to the range from 200 to the maximum width of
     * the message bubble.
     */
    public @Nullable Long width() {
        return width;
    }

    /**
     * Height of the widget in logical pixels; omit if the height of the widget isn't fixed. The
     * height is clamped by the app to the range 50-600.
     */
    public @Nullable Long height() {
        return height;
    }

    /**
     * Public data of the widget, 0-1024 bytes, which will be available wherever the widget is
     * shown. If the widget is shared, then all messages with it will have the same public data.
     */
    public @Nullable String publicData() {
        return publicData;
    }

    /**
     * Data of the widget, which is specific to the message, 0-1024 bytes
     */
    public @Nullable String chatData() {
        return chatData;
    }

    /**
     * Widget caption, 0-1024 characters after entities parsing
     */
    public @Nullable String caption() {
        return caption;
    }

    /**
     * Mode for parsing entities in the widget caption. See formatting options for more details.
     */
    public @Nullable ParseMode parseMode() {
        return parseMode;
    }

    /**
     * List of special entities that appear in the caption, which can be specified instead of
     * parse_mode
     */
    public @Nullable List<MessageEntity> captionEntities() {
        return captionEntities;
    }

    /**
     * Pass True if the caption must be shown above the widget
     */
    public @Nullable Boolean showCaptionAboveMedia() {
        return showCaptionAboveMedia;
    }

    /**
     * Pass True to allow the widget to send queries to the bot
     */
    public @Nullable Boolean allowQueries() {
        return allowQueries;
    }

    /**
     * Pass True to create a shared widget. Each message sent from the result creates a separate
     * shared widget, whose identifier is received by the bot only in the field widget_id of queries
     * from the widget. To send an existing shared widget in response to an inline query, use
     * InputSharedWidgetMessageContent instead.
     */
    public @Nullable Boolean isShared() {
        return isShared;
    }

    public InputWidgetMessageContent withHtml(String html) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withWidth(@Nullable Long width) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withHeight(@Nullable Long height) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withPublicData(@Nullable String publicData) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withChatData(@Nullable String chatData) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withCaption(@Nullable String caption) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withParseMode(@Nullable ParseMode parseMode) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withAllowQueries(@Nullable Boolean allowQueries) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    public InputWidgetMessageContent withIsShared(@Nullable Boolean isShared) {
        return new InputWidgetMessageContent(html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputWidgetMessageContent)) {
            return false;
        }
        InputWidgetMessageContent that = (InputWidgetMessageContent) o;
        return Objects.equals(this.html, that.html)
                && Objects.equals(this.width, that.width)
                && Objects.equals(this.height, that.height)
                && Objects.equals(this.publicData, that.publicData)
                && Objects.equals(this.chatData, that.chatData)
                && Objects.equals(this.caption, that.caption)
                && Objects.equals(this.parseMode, that.parseMode)
                && Objects.equals(this.captionEntities, that.captionEntities)
                && Objects.equals(this.showCaptionAboveMedia, that.showCaptionAboveMedia)
                && Objects.equals(this.allowQueries, that.allowQueries)
                && Objects.equals(this.isShared, that.isShared);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.html, this.width, this.height, this.publicData, this.chatData, this.caption, this.parseMode, this.captionEntities, this.showCaptionAboveMedia, this.allowQueries, this.isShared);
    }

    @Override
    public String toString() {
        return "InputWidgetMessageContent[html=" + this.html
                + ", width=" + this.width
                + ", height=" + this.height
                + ", publicData=" + this.publicData
                + ", chatData=" + this.chatData
                + ", caption=" + this.caption
                + ", parseMode=" + this.parseMode
                + ", captionEntities=" + this.captionEntities
                + ", showCaptionAboveMedia=" + this.showCaptionAboveMedia
                + ", allowQueries=" + this.allowQueries
                + ", isShared=" + this.isShared
                + "]";
    }
}
