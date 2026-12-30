package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A hashtag.
 *
 * @param type Type of the rich text, always 'hashtag'
 * @param text The text
 * @param hashtag The hashtag
 * @see <a href="https://core.telegram.org/bots/api#richtexthashtag">RichTextHashtag in the Bot API</a>
 */
@JsonDeserialize
public record RichTextHashtag(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("hashtag") String hashtag
) implements RichText {

    public static RichTextHashtag of(RichText text, String hashtag) {
        return new RichTextHashtag(RichTextType.HASHTAG, text, hashtag);
    }

    public RichTextHashtag withText(RichText text) {
        return new RichTextHashtag(type, text, hashtag);
    }

    public RichTextHashtag withHashtag(String hashtag) {
        return new RichTextHashtag(type, text, hashtag);
    }
}
