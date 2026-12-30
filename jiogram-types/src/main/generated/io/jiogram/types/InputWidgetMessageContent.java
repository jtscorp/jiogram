package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Represents the content of a message with an HTML widget to be sent as the result of an inline
 * query. Currently, widgets can't be sent in response to inline queries in the production
 * environment.
 *
 * @param html HTML code of the widget, 1-32768 bytes. The code must not exceed 4096 bytes when
 *     compressed by zlib with the maximum compression level.
 * @param width Width of the widget in logical pixels; omit if the widget must occupy the whole
 *     width of the message bubble. The width is clamped by the app to the range from 200 to the
 *     maximum width of the message bubble.
 * @param height Height of the widget in logical pixels; omit if the height of the widget isn't
 *     fixed. The height is clamped by the app to the range 50-600.
 * @param publicData Public data of the widget, 0-1024 bytes, which will be available wherever the
 *     widget is shown. If the widget is shared, then all messages with it will have the same public
 *     data.
 * @param chatData Data of the widget, which is specific to the message, 0-1024 bytes
 * @param caption Widget caption, 0-1024 characters after entities parsing
 * @param parseMode Mode for parsing entities in the widget caption. See formatting options for more
 *     details.
 * @param captionEntities List of special entities that appear in the caption, which can be
 *     specified instead of parse_mode
 * @param showCaptionAboveMedia Pass True if the caption must be shown above the widget
 * @param allowQueries Pass True to allow the widget to send queries to the bot
 * @param isShared Pass True to create a shared widget. Each message sent from the result creates a
 *     separate shared widget, whose identifier is received by the bot only in the field widget_id
 *     of queries from the widget. To send an existing shared widget in response to an inline query,
 *     use InputSharedWidgetMessageContent instead.
 * @see <a href="https://core.telegram.org/bots/api#inputwidgetmessagecontent">InputWidgetMessageContent in the Bot API</a>
 */
public record InputWidgetMessageContent(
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
    @JsonProperty("is_shared") @Nullable Boolean isShared
) implements InputMessageContent {

    public static InputWidgetMessageContent of(String html) {
        return new InputWidgetMessageContent(html, null, null, null, null, null, null, null, null, null, null);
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
}
