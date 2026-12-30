package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ReplyMarkup;

/**
 * Describes a media element embedded in an outgoing rich message.
 *
 * @param id Unique identifier of the media used in a tg://photo?id=, tg://video?id=,
 *     tg://document?id=, or tg://audio?id= link. 1-64 characters, only A-Z, a-z, 0-9, _ and - are
 *     allowed.
 * @param media The media to be sent. Everything except the media itself and its properties is
 *     ignored.
 * @see <a href="https://core.telegram.org/bots/api#inputrichmessagemedia">InputRichMessageMedia in the Bot API</a>
 */
public record InputRichMessageMedia(
    @JsonProperty("id") String id,
    @JsonProperty("media") ReplyMarkup media
) {

    public InputRichMessageMedia withId(String id) {
        return new InputRichMessageMedia(id, media);
    }

    public InputRichMessageMedia withMedia(ReplyMarkup media) {
        return new InputRichMessageMedia(id, media);
    }
}
