package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.InputMediaType;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Represents a live photo to be sent.
 *
 * @param type Type of the media, must be live_photo
 * @param media Video of the live photo to send. Pass a file_id to send a file that exists on the
 *     Telegram servers (recommended) or pass 'attach://&lt;file_attach_name&gt;' to upload a new
 *     one using multipart/form-data under &lt;file_attach_name&gt; name. More information on
 *     Sending Files. Sending live photos by a URL is currently unsupported.
 * @param photo The static photo to send. Pass a file_id to send a file that exists on the Telegram
 *     servers (recommended) or pass 'attach://&lt;file_attach_name&gt;' to upload a new one using
 *     multipart/form-data under &lt;file_attach_name&gt; name. More information on Sending Files.
 *     Sending live photos by a URL is currently unsupported.
 * @param caption Caption of the live photo to be sent, 0-1024 characters after entities parsing
 * @param parseMode Mode for parsing entities in the live photo caption. See formatting options for
 *     more details.
 * @param captionEntities List of special entities that appear in the caption, which can be
 *     specified instead of parse_mode
 * @param showCaptionAboveMedia Pass True if the caption must be shown above the message media
 * @param hasSpoiler Pass True if the live photo needs to be covered with a spoiler animation
 * @see <a href="https://core.telegram.org/bots/api#inputmedialivephoto">InputMediaLivePhoto in the Bot API</a>
 */
public record InputMediaLivePhoto(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputMediaType type,
    @JsonProperty("media") InputFileOrString media,
    @JsonProperty("photo") InputFileOrString photo,
    @JsonProperty("caption") @Nullable String caption,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
    @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
    @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler
) implements InputMedia, InputPollMedia, InputPollOptionMedia {

    public static InputMediaLivePhoto of(InputFileOrString media, InputFileOrString photo) {
        return new InputMediaLivePhoto(InputMediaType.LIVE_PHOTO, media, photo, null, null, null, null, null);
    }

    public InputMediaLivePhoto withMedia(InputFileOrString media) {
        return new InputMediaLivePhoto(type, media, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaLivePhoto withPhoto(InputFileOrString photo) {
        return new InputMediaLivePhoto(type, media, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaLivePhoto withCaption(@Nullable String caption) {
        return new InputMediaLivePhoto(type, media, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaLivePhoto withParseMode(@Nullable ParseMode parseMode) {
        return new InputMediaLivePhoto(type, media, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaLivePhoto withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new InputMediaLivePhoto(type, media, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaLivePhoto withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new InputMediaLivePhoto(type, media, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }

    public InputMediaLivePhoto withHasSpoiler(@Nullable Boolean hasSpoiler) {
        return new InputMediaLivePhoto(type, media, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler);
    }
}
