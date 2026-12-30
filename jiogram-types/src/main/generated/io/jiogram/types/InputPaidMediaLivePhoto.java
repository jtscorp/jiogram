package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.InputPaidMediaType;

/**
 * The paid media to send is a live photo.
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
 * @see <a href="https://core.telegram.org/bots/api#inputpaidmedialivephoto">InputPaidMediaLivePhoto in the Bot API</a>
 */
public record InputPaidMediaLivePhoto(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPaidMediaType type,
    @JsonProperty("media") InputFileOrString media,
    @JsonProperty("photo") InputFileOrString photo
) implements InputPaidMedia {

    public static InputPaidMediaLivePhoto of(InputFileOrString media, InputFileOrString photo) {
        return new InputPaidMediaLivePhoto(InputPaidMediaType.LIVE_PHOTO, media, photo);
    }

    public InputPaidMediaLivePhoto withMedia(InputFileOrString media) {
        return new InputPaidMediaLivePhoto(type, media, photo);
    }

    public InputPaidMediaLivePhoto withPhoto(InputFileOrString photo) {
        return new InputPaidMediaLivePhoto(type, media, photo);
    }
}
