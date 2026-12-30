package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.InputPaidMediaType;
import java.util.Objects;

/**
 * The paid media to send is a live photo.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputpaidmedialivephoto">InputPaidMediaLivePhoto in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputPaidMediaLivePhoto implements InputPaidMedia {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputPaidMediaType type;

    @JsonProperty("media")
    private final InputFileOrString media;

    @JsonProperty("photo")
    private final InputFileOrString photo;

    /**
     * Creates a new {@code InputPaidMediaLivePhoto} instance.
     *
     * @param type Type of the media, must be live_photo
     * @param media Video of the live photo to send. Pass a file_id to send a file that exists on
     *     the Telegram servers (recommended) or pass 'attach://&lt;file_attach_name&gt;' to upload
     *     a new one using multipart/form-data under &lt;file_attach_name&gt; name. More information
     *     on Sending Files. Sending live photos by a URL is currently unsupported.
     * @param photo The static photo to send. Pass a file_id to send a file that exists on the
     *     Telegram servers (recommended) or pass 'attach://&lt;file_attach_name&gt;' to upload a
     *     new one using multipart/form-data under &lt;file_attach_name&gt; name. More information
     *     on Sending Files. Sending live photos by a URL is currently unsupported.
     */
    @JsonCreator
    public InputPaidMediaLivePhoto(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPaidMediaType type,
            @JsonProperty("media") InputFileOrString media,
            @JsonProperty("photo") InputFileOrString photo) {
        this.type = type;
        this.media = media;
        this.photo = photo;
    }

    public static InputPaidMediaLivePhoto of(InputFileOrString media, InputFileOrString photo) {
        return new InputPaidMediaLivePhoto(InputPaidMediaType.LIVE_PHOTO, media, photo);
    }

    /**
     * Type of the media, must be live_photo
     */
    public InputPaidMediaType type() {
        return type;
    }

    /**
     * Video of the live photo to send. Pass a file_id to send a file that exists on the Telegram
     * servers (recommended) or pass 'attach://&lt;file_attach_name&gt;' to upload a new one using
     * multipart/form-data under &lt;file_attach_name&gt; name. More information on Sending Files.
     * Sending live photos by a URL is currently unsupported.
     */
    public InputFileOrString media() {
        return media;
    }

    /**
     * The static photo to send. Pass a file_id to send a file that exists on the Telegram servers
     * (recommended) or pass 'attach://&lt;file_attach_name&gt;' to upload a new one using
     * multipart/form-data under &lt;file_attach_name&gt; name. More information on Sending Files.
     * Sending live photos by a URL is currently unsupported.
     */
    public InputFileOrString photo() {
        return photo;
    }

    public InputPaidMediaLivePhoto withMedia(InputFileOrString media) {
        return new InputPaidMediaLivePhoto(type, media, photo);
    }

    public InputPaidMediaLivePhoto withPhoto(InputFileOrString photo) {
        return new InputPaidMediaLivePhoto(type, media, photo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputPaidMediaLivePhoto)) {
            return false;
        }
        InputPaidMediaLivePhoto that = (InputPaidMediaLivePhoto) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.media, that.media)
                && Objects.equals(this.photo, that.photo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.media, this.photo);
    }

    @Override
    public String toString() {
        return "InputPaidMediaLivePhoto[type=" + this.type
                + ", media=" + this.media
                + ", photo=" + this.photo
                + "]";
    }
}
