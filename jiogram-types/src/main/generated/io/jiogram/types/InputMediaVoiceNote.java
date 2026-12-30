package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Represents a voice message file to be sent.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputmediavoicenote">InputMediaVoiceNote in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputMediaVoiceNote {

    @JsonProperty("type")
    private final String type;

    @JsonProperty("media")
    private final InputFileOrString media;

    @JsonProperty("caption")
    private final @Nullable String caption;

    @JsonProperty("parse_mode")
    private final @Nullable ParseMode parseMode;

    @JsonProperty("caption_entities")
    private final @Nullable List<MessageEntity> captionEntities;

    @JsonProperty("duration")
    private final @Nullable Long duration;

    /**
     * Creates a new {@code InputMediaVoiceNote} instance.
     *
     * @param type Type of the media, must be voice_note
     * @param media File to send. Pass a file_id to send a file that exists on the Telegram servers
     *     (recommended), pass an HTTP URL for Telegram to get a file from the Internet, or pass
     *     "attach://&lt;file_attach_name&gt;" to upload a new one using multipart/form-data under
     *     &lt;file_attach_name&gt; name. More information on Sending Files
     * @param caption Caption of the voice message to be sent, 0-1024 characters after entities
     *     parsing
     * @param parseMode Mode for parsing entities in the voice message caption. See formatting
     *     options for more details.
     * @param captionEntities List of special entities that appear in the caption, which can be
     *     specified instead of parse_mode
     * @param duration Duration of the voice message in seconds
     */
    @JsonCreator
    public InputMediaVoiceNote(
            @JsonProperty("type") String type,
            @JsonProperty("media") InputFileOrString media,
            @JsonProperty("caption") @Nullable String caption,
            @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
            @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
            @JsonProperty("duration") @Nullable Long duration) {
        this.type = type;
        this.media = media;
        this.caption = caption;
        this.parseMode = parseMode;
        this.captionEntities = captionEntities;
        this.duration = duration;
    }

    public static InputMediaVoiceNote of(String type, InputFileOrString media) {
        return new InputMediaVoiceNote(type, media, null, null, null, null);
    }

    /**
     * Type of the media, must be voice_note
     */
    public String type() {
        return type;
    }

    /**
     * File to send. Pass a file_id to send a file that exists on the Telegram servers
     * (recommended), pass an HTTP URL for Telegram to get a file from the Internet, or pass
     * "attach://&lt;file_attach_name&gt;" to upload a new one using multipart/form-data under
     * &lt;file_attach_name&gt; name. More information on Sending Files
     */
    public InputFileOrString media() {
        return media;
    }

    /**
     * Caption of the voice message to be sent, 0-1024 characters after entities parsing
     */
    public @Nullable String caption() {
        return caption;
    }

    /**
     * Mode for parsing entities in the voice message caption. See formatting options for more
     * details.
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
     * Duration of the voice message in seconds
     */
    public @Nullable Long duration() {
        return duration;
    }

    public InputMediaVoiceNote withType(String type) {
        return new InputMediaVoiceNote(type, media, caption, parseMode, captionEntities, duration);
    }

    public InputMediaVoiceNote withMedia(InputFileOrString media) {
        return new InputMediaVoiceNote(type, media, caption, parseMode, captionEntities, duration);
    }

    public InputMediaVoiceNote withCaption(@Nullable String caption) {
        return new InputMediaVoiceNote(type, media, caption, parseMode, captionEntities, duration);
    }

    public InputMediaVoiceNote withParseMode(@Nullable ParseMode parseMode) {
        return new InputMediaVoiceNote(type, media, caption, parseMode, captionEntities, duration);
    }

    public InputMediaVoiceNote withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new InputMediaVoiceNote(type, media, caption, parseMode, captionEntities, duration);
    }

    public InputMediaVoiceNote withDuration(@Nullable Long duration) {
        return new InputMediaVoiceNote(type, media, caption, parseMode, captionEntities, duration);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputMediaVoiceNote)) {
            return false;
        }
        InputMediaVoiceNote that = (InputMediaVoiceNote) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.media, that.media)
                && Objects.equals(this.caption, that.caption)
                && Objects.equals(this.parseMode, that.parseMode)
                && Objects.equals(this.captionEntities, that.captionEntities)
                && Objects.equals(this.duration, that.duration);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.media, this.caption, this.parseMode, this.captionEntities, this.duration);
    }

    @Override
    public String toString() {
        return "InputMediaVoiceNote[type=" + this.type
                + ", media=" + this.media
                + ", caption=" + this.caption
                + ", parseMode=" + this.parseMode
                + ", captionEntities=" + this.captionEntities
                + ", duration=" + this.duration
                + "]";
    }
}
