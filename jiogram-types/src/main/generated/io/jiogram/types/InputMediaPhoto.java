package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.InputMediaType;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Represents a photo to be sent.
 *
 * @param type Type of the media, must be photo
 * @param media File to send. Pass a file_id to send a file that exists on the Telegram servers
 *     (recommended), pass an HTTP URL for Telegram to get a file from the Internet, or pass
 *     'attach://&lt;file_attach_name&gt;' to upload a new one using multipart/form-data under
 *     &lt;file_attach_name&gt; name. More information on Sending Files
 * @param caption Caption of the photo to be sent, 0-1024 characters after entities parsing
 * @param parseMode Mode for parsing entities in the photo caption. See formatting options for more
 *     details.
 * @param captionEntities List of special entities that appear in the caption, which can be
 *     specified instead of parse_mode
 * @param showCaptionAboveMedia Pass True if the caption must be shown above the message media
 * @param hasSpoiler Pass True if the photo needs to be covered with a spoiler animation
 * @see <a href="https://core.telegram.org/bots/api#inputmediaphoto">InputMediaPhoto in the Bot API</a>
 */
public record InputMediaPhoto(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputMediaType type,
    @JsonProperty("media") InputFileOrString media,
    @JsonProperty("caption") @Nullable String caption,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
    @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
    @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler
) implements InputMedia, InputPollMedia, InputPollOptionMedia {

    public static InputMediaPhoto of(InputFileOrString media) {
        return new InputMediaPhoto(InputMediaType.PHOTO, media, null, null, null, null, null);
    }

    public InputMediaPhoto withMedia(InputFileOrString media) {
        return new InputMediaPhoto(type, media, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaPhoto withCaption(@Nullable String caption) {
        return new InputMediaPhoto(type, media, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaPhoto withParseMode(@Nullable ParseMode parseMode) {
        return new InputMediaPhoto(type, media, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaPhoto withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new InputMediaPhoto(type, media, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaPhoto withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new InputMediaPhoto(type, media, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaPhoto withHasSpoiler(@Nullable Boolean hasSpoiler) {
        return new InputMediaPhoto(type, media, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }
}
