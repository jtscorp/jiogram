package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputFileOrString;
import io.jiogram.types.InputPollOptionMediaType;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Represents a sticker file to be sent.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputmediasticker">InputMediaSticker in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputMediaSticker implements InputPollOptionMedia {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputPollOptionMediaType type;

    @JsonProperty("media")
    private final InputFileOrString media;

    @JsonProperty("emoji")
    private final @Nullable String emoji;

    /**
     * Creates a new {@code InputMediaSticker} instance.
     *
     * @param type Type of the media, must be sticker
     * @param media File to send. Pass a file_id to send a file that exists on the Telegram servers
     *     (recommended), pass an HTTP URL for Telegram to get a .WEBP sticker from the Internet, or
     *     pass 'attach://&lt;file_attach_name&gt;' to upload a new .WEBP, .TGS, or .WEBM sticker
     *     using multipart/form-data under &lt;file_attach_name&gt; name. More information on
     *     Sending Files
     * @param emoji Emoji associated with the sticker; only for just uploaded stickers
     */
    @JsonCreator
    public InputMediaSticker(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPollOptionMediaType type,
            @JsonProperty("media") InputFileOrString media,
            @JsonProperty("emoji") @Nullable String emoji) {
        this.type = type;
        this.media = media;
        this.emoji = emoji;
    }

    public static InputMediaSticker of(InputFileOrString media) {
        return new InputMediaSticker(InputPollOptionMediaType.STICKER, media, null);
    }

    /**
     * Type of the media, must be sticker
     */
    public InputPollOptionMediaType type() {
        return type;
    }

    /**
     * File to send. Pass a file_id to send a file that exists on the Telegram servers
     * (recommended), pass an HTTP URL for Telegram to get a .WEBP sticker from the Internet, or
     * pass 'attach://&lt;file_attach_name&gt;' to upload a new .WEBP, .TGS, or .WEBM sticker using
     * multipart/form-data under &lt;file_attach_name&gt; name. More information on Sending Files
     */
    public InputFileOrString media() {
        return media;
    }

    /**
     * Emoji associated with the sticker; only for just uploaded stickers
     */
    public @Nullable String emoji() {
        return emoji;
    }

    public InputMediaSticker withMedia(InputFileOrString media) {
        return new InputMediaSticker(type, media, emoji);
    }

    public InputMediaSticker withEmoji(@Nullable String emoji) {
        return new InputMediaSticker(type, media, emoji);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputMediaSticker)) {
            return false;
        }
        InputMediaSticker that = (InputMediaSticker) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.media, that.media)
                && Objects.equals(this.emoji, that.emoji);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.media, this.emoji);
    }

    @Override
    public String toString() {
        return "InputMediaSticker[type=" + this.type
                + ", media=" + this.media
                + ", emoji=" + this.emoji
                + "]";
    }
}
