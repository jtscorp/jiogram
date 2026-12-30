package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Represents a voice message file to be sent.
 *
 * @param type Type of the media, must be voice_note
 * @param media File to send. Pass a file_id to send a file that exists on the Telegram servers
 *     (recommended), pass an HTTP URL for Telegram to get a file from the Internet, or pass
 *     "attach://&lt;file_attach_name&gt;" to upload a new one using multipart/form-data under
 *     &lt;file_attach_name&gt; name. More information on Sending Files
 * @param caption Caption of the voice message to be sent, 0-1024 characters after entities parsing
 * @param parseMode Mode for parsing entities in the voice message caption. See formatting options
 *     for more details.
 * @param captionEntities List of special entities that appear in the caption, which can be
 *     specified instead of parse_mode
 * @param duration Duration of the voice message in seconds
 * @see <a href="https://core.telegram.org/bots/api#inputmediavoicenote">InputMediaVoiceNote in the Bot API</a>
 */
public record InputMediaVoiceNote(
    @JsonProperty("type") String type,
    @JsonProperty("media") InputFileOrString media,
    @JsonProperty("caption") @Nullable String caption,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
    @JsonProperty("duration") @Nullable Long duration
) {

    public static InputMediaVoiceNote of(String type, InputFileOrString media) {
        return new InputMediaVoiceNote(type, media, null, null, null, null);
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
}
