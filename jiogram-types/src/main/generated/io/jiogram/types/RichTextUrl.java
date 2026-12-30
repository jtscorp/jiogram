package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A text with a link.
 *
 * @param type Type of the rich text, always 'url'
 * @param text The text
 * @param url URL of the link
 * @see <a href="https://core.telegram.org/bots/api#richtexturl">RichTextUrl in the Bot API</a>
 */
@JsonDeserialize
public record RichTextUrl(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("url") String url
) implements RichText {

    public static RichTextUrl of(RichText text, String url) {
        return new RichTextUrl(RichTextType.URL, text, url);
    }

    public RichTextUrl withText(RichText text) {
        return new RichTextUrl(type, text, url);
    }

    public RichTextUrl withUrl(String url) {
        return new RichTextUrl(type, text, url);
    }
}
