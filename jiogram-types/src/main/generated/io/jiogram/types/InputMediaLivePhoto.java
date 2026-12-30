package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.InputMediaType;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Represents a live photo to be sent.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputmedialivephoto">InputMediaLivePhoto in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputMediaLivePhoto implements InputMedia, InputPollMedia, InputPollOptionMedia {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputMediaType type;

    @JsonProperty("media")
    private final InputFileOrString media;

    @JsonProperty("photo")
    private final InputFileOrString photo;

    @JsonProperty("caption")
    private final @Nullable String caption;

    @JsonProperty("parse_mode")
    private final @Nullable ParseMode parseMode;

    @JsonProperty("caption_entities")
    private final @Nullable List<MessageEntity> captionEntities;

    @JsonProperty("show_caption_above_media")
    private final @Nullable Boolean showCaptionAboveMedia;

    @JsonProperty("has_spoiler")
    private final @Nullable Boolean hasSpoiler;

    /**
     * Creates a new {@code InputMediaLivePhoto} instance.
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
     * @param caption Caption of the live photo to be sent, 0-1024 characters after entities parsing
     * @param parseMode Mode for parsing entities in the live photo caption. See formatting options
     *     for more details.
     * @param captionEntities List of special entities that appear in the caption, which can be
     *     specified instead of parse_mode
     * @param showCaptionAboveMedia Pass True if the caption must be shown above the message media
     * @param hasSpoiler Pass True if the live photo needs to be covered with a spoiler animation
     */
    @JsonCreator
    public InputMediaLivePhoto(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputMediaType type,
            @JsonProperty("media") InputFileOrString media,
            @JsonProperty("photo") InputFileOrString photo,
            @JsonProperty("caption") @Nullable String caption,
            @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
            @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
            @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
            @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler) {
        this.type = type;
        this.media = media;
        this.photo = photo;
        this.caption = caption;
        this.parseMode = parseMode;
        this.captionEntities = captionEntities;
        this.showCaptionAboveMedia = showCaptionAboveMedia;
        this.hasSpoiler = hasSpoiler;
    }

    public static InputMediaLivePhoto of(InputFileOrString media, InputFileOrString photo) {
        return new InputMediaLivePhoto(InputMediaType.LIVE_PHOTO, media, photo, null, null, null, null, null);
    }

    /**
     * Type of the media, must be live_photo
     */
    public InputMediaType type() {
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

    /**
     * Caption of the live photo to be sent, 0-1024 characters after entities parsing
     */
    public @Nullable String caption() {
        return caption;
    }

    /**
     * Mode for parsing entities in the live photo caption. See formatting options for more details.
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
     * Pass True if the caption must be shown above the message media
     */
    public @Nullable Boolean showCaptionAboveMedia() {
        return showCaptionAboveMedia;
    }

    /**
     * Pass True if the live photo needs to be covered with a spoiler animation
     */
    public @Nullable Boolean hasSpoiler() {
        return hasSpoiler;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputMediaLivePhoto)) {
            return false;
        }
        InputMediaLivePhoto that = (InputMediaLivePhoto) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.media, that.media)
                && Objects.equals(this.photo, that.photo)
                && Objects.equals(this.caption, that.caption)
                && Objects.equals(this.parseMode, that.parseMode)
                && Objects.equals(this.captionEntities, that.captionEntities)
                && Objects.equals(this.showCaptionAboveMedia, that.showCaptionAboveMedia)
                && Objects.equals(this.hasSpoiler, that.hasSpoiler);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.media, this.photo, this.caption, this.parseMode, this.captionEntities, this.showCaptionAboveMedia, this.hasSpoiler);
    }

    @Override
    public String toString() {
        return "InputMediaLivePhoto[type=" + this.type
                + ", media=" + this.media
                + ", photo=" + this.photo
                + ", caption=" + this.caption
                + ", parseMode=" + this.parseMode
                + ", captionEntities=" + this.captionEntities
                + ", showCaptionAboveMedia=" + this.showCaptionAboveMedia
                + ", hasSpoiler=" + this.hasSpoiler
                + "]";
    }
}
