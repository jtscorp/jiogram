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
 * Represents the content of a message with a shared widget to be sent as the result of an inline
 * query. Currently, widgets can't be sent in response to inline queries in the production
 * environment.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputsharedwidgetmessagecontent">InputSharedWidgetMessageContent in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputSharedWidgetMessageContent implements InputMessageContent {

    @JsonProperty("widget_id")
    private final String widgetId;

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

    /**
     * Creates a new {@code InputSharedWidgetMessageContent} instance.
     *
     * @param widgetId Unique identifier of the shared widget created by the bot
     * @param chatData Data of the widget, which is specific to the message, 0-1024 bytes
     * @param caption Widget caption, 0-1024 characters after entities parsing
     * @param parseMode Mode for parsing entities in the widget caption. See formatting options for
     *     more details.
     * @param captionEntities List of special entities that appear in the caption, which can be
     *     specified instead of parse_mode
     * @param showCaptionAboveMedia Pass True if the caption must be shown above the widget
     */
    @JsonCreator
    public InputSharedWidgetMessageContent(
            @JsonProperty("widget_id") String widgetId,
            @JsonProperty("chat_data") @Nullable String chatData,
            @JsonProperty("caption") @Nullable String caption,
            @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
            @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
            @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia) {
        this.widgetId = widgetId;
        this.chatData = chatData;
        this.caption = caption;
        this.parseMode = parseMode;
        this.captionEntities = captionEntities;
        this.showCaptionAboveMedia = showCaptionAboveMedia;
    }

    public static InputSharedWidgetMessageContent of(String widgetId) {
        return new InputSharedWidgetMessageContent(widgetId, null, null, null, null, null);
    }

    /**
     * Unique identifier of the shared widget created by the bot
     */
    public String widgetId() {
        return widgetId;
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

    public InputSharedWidgetMessageContent withWidgetId(String widgetId) {
        return new InputSharedWidgetMessageContent(widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia);
    }

    public InputSharedWidgetMessageContent withChatData(@Nullable String chatData) {
        return new InputSharedWidgetMessageContent(widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia);
    }

    public InputSharedWidgetMessageContent withCaption(@Nullable String caption) {
        return new InputSharedWidgetMessageContent(widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia);
    }

    public InputSharedWidgetMessageContent withParseMode(@Nullable ParseMode parseMode) {
        return new InputSharedWidgetMessageContent(widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia);
    }

    public InputSharedWidgetMessageContent withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new InputSharedWidgetMessageContent(widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia);
    }

    public InputSharedWidgetMessageContent withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new InputSharedWidgetMessageContent(widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputSharedWidgetMessageContent)) {
            return false;
        }
        InputSharedWidgetMessageContent that = (InputSharedWidgetMessageContent) o;
        return Objects.equals(this.widgetId, that.widgetId)
                && Objects.equals(this.chatData, that.chatData)
                && Objects.equals(this.caption, that.caption)
                && Objects.equals(this.parseMode, that.parseMode)
                && Objects.equals(this.captionEntities, that.captionEntities)
                && Objects.equals(this.showCaptionAboveMedia, that.showCaptionAboveMedia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.widgetId, this.chatData, this.caption, this.parseMode, this.captionEntities, this.showCaptionAboveMedia);
    }

    @Override
    public String toString() {
        return "InputSharedWidgetMessageContent[widgetId=" + this.widgetId
                + ", chatData=" + this.chatData
                + ", caption=" + this.caption
                + ", parseMode=" + this.parseMode
                + ", captionEntities=" + this.captionEntities
                + ", showCaptionAboveMedia=" + this.showCaptionAboveMedia
                + "]";
    }
}
