package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.InputPollOptionMediaType;
import org.jspecify.annotations.Nullable;

/**
 * Represents a sticker file to be sent.
 *
 * @param type Type of the media, must be sticker
 * @param media File to send. Pass a file_id to send a file that exists on the Telegram servers
 *     (recommended), pass an HTTP URL for Telegram to get a .WEBP sticker from the Internet, or
 *     pass 'attach://&lt;file_attach_name&gt;' to upload a new .WEBP, .TGS, or .WEBM sticker using
 *     multipart/form-data under &lt;file_attach_name&gt; name. More information on Sending Files
 * @param emoji Emoji associated with the sticker; only for just uploaded stickers
 * @see <a href="https://core.telegram.org/bots/api#inputmediasticker">InputMediaSticker in the Bot API</a>
 */
public record InputMediaSticker(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPollOptionMediaType type,
    @JsonProperty("media") InputFileOrString media,
    @JsonProperty("emoji") @Nullable String emoji
) implements InputPollOptionMedia {

    public static InputMediaSticker of(InputFileOrString media) {
        return new InputMediaSticker(InputPollOptionMediaType.STICKER, media, null);
    }

    public InputMediaSticker withMedia(InputFileOrString media) {
        return new InputMediaSticker(type, media, emoji);
    }

    public InputMediaSticker withEmoji(@Nullable String emoji) {
        return new InputMediaSticker(type, media, emoji);
    }
}
