package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputPollOptionMediaType;

/**
 * Represents an HTTP link to be sent.
 *
 * @param type Type of the media, must be link
 * @param url HTTP URL of the link
 * @see <a href="https://core.telegram.org/bots/api#inputmedialink">InputMediaLink in the Bot API</a>
 */
public record InputMediaLink(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPollOptionMediaType type,
    @JsonProperty("url") String url
) implements InputPollOptionMedia {

    public static InputMediaLink of(String url) {
        return new InputMediaLink(InputPollOptionMediaType.LINK, url);
    }

    public InputMediaLink withUrl(String url) {
        return new InputMediaLink(type, url);
    }
}
