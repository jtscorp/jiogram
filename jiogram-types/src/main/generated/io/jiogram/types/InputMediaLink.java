package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputPollOptionMediaType;
import java.util.Objects;

/**
 * Represents an HTTP link to be sent.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputmedialink">InputMediaLink in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputMediaLink implements InputPollOptionMedia {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputPollOptionMediaType type;

    @JsonProperty("url")
    private final String url;

    /**
     * Creates a new {@code InputMediaLink} instance.
     *
     * @param type Type of the media, must be link
     * @param url HTTP URL of the link
     */
    @JsonCreator
    public InputMediaLink(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPollOptionMediaType type,
            @JsonProperty("url") String url) {
        this.type = type;
        this.url = url;
    }

    public static InputMediaLink of(String url) {
        return new InputMediaLink(InputPollOptionMediaType.LINK, url);
    }

    /**
     * Type of the media, must be link
     */
    public InputPollOptionMediaType type() {
        return type;
    }

    /**
     * HTTP URL of the link
     */
    public String url() {
        return url;
    }

    public InputMediaLink withUrl(String url) {
        return new InputMediaLink(type, url);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputMediaLink)) {
            return false;
        }
        InputMediaLink that = (InputMediaLink) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.url, that.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.url);
    }

    @Override
    public String toString() {
        return "InputMediaLink[type=" + this.type
                + ", url=" + this.url
                + "]";
    }
}
