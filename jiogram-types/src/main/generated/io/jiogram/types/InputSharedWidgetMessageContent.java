package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Represents the content of a message with a shared widget to be sent as the result of an inline
 * query. Currently, widgets can't be sent in response to inline queries in the production
 * environment.
 *
 * @param widgetId Unique identifier of the shared widget created by the bot
 * @param chatData Data of the widget, which is specific to the message, 0-1024 bytes
 * @param caption Widget caption, 0-1024 characters after entities parsing
 * @param parseMode Mode for parsing entities in the widget caption. See formatting options for more
 *     details.
 * @param captionEntities List of special entities that appear in the caption, which can be
 *     specified instead of parse_mode
 * @param showCaptionAboveMedia Pass True if the caption must be shown above the widget
 * @see <a href="https://core.telegram.org/bots/api#inputsharedwidgetmessagecontent">InputSharedWidgetMessageContent in the Bot API</a>
 */
public record InputSharedWidgetMessageContent(
    @JsonProperty("widget_id") String widgetId,
    @JsonProperty("chat_data") @Nullable String chatData,
    @JsonProperty("caption") @Nullable String caption,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
    @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia
) implements InputMessageContent {

    public static InputSharedWidgetMessageContent of(String widgetId) {
        return new InputSharedWidgetMessageContent(widgetId, null, null, null, null, null);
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
}
