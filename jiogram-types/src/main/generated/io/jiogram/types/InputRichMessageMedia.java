package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ReplyMarkup;
import java.util.Objects;

/**
 * Describes a media element embedded in an outgoing rich message.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichmessagemedia">InputRichMessageMedia in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichMessageMedia {

    @JsonProperty("id")
    private final String id;

    @JsonProperty("media")
    private final ReplyMarkup media;

    /**
     * Creates a new {@code InputRichMessageMedia} instance.
     *
     * @param id Unique identifier of the media used in a tg://photo?id=, tg://video?id=,
     *     tg://document?id=, or tg://audio?id= link. 1-64 characters, only A-Z, a-z, 0-9, _ and -
     *     are allowed.
     * @param media The media to be sent. Everything except the media itself and its properties is
     *     ignored.
     */
    @JsonCreator
    public InputRichMessageMedia(
            @JsonProperty("id") String id,
            @JsonProperty("media") ReplyMarkup media) {
        this.id = id;
        this.media = media;
    }

    /**
     * Unique identifier of the media used in a tg://photo?id=, tg://video?id=, tg://document?id=,
     * or tg://audio?id= link. 1-64 characters, only A-Z, a-z, 0-9, _ and - are allowed.
     */
    public String id() {
        return id;
    }

    /**
     * The media to be sent. Everything except the media itself and its properties is ignored.
     */
    public ReplyMarkup media() {
        return media;
    }

    public InputRichMessageMedia withId(String id) {
        return new InputRichMessageMedia(id, media);
    }

    public InputRichMessageMedia withMedia(ReplyMarkup media) {
        return new InputRichMessageMedia(id, media);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichMessageMedia)) {
            return false;
        }
        InputRichMessageMedia that = (InputRichMessageMedia) o;
        return Objects.equals(this.id, that.id)
                && Objects.equals(this.media, that.media);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.media);
    }

    @Override
    public String toString() {
        return "InputRichMessageMedia[id=" + this.id
                + ", media=" + this.media
                + "]";
    }
}
