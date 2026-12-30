package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * A cashtag.
 *
 * @param type Type of the rich text, always 'cashtag'
 * @param text The text
 * @param cashtag The cashtag
 * @see <a href="https://core.telegram.org/bots/api#richtextcashtag">RichTextCashtag in the Bot API</a>
 */
@JsonDeserialize
public record RichTextCashtag(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("cashtag") String cashtag
) implements RichText {

    public static RichTextCashtag of(RichText text, String cashtag) {
        return new RichTextCashtag(RichTextType.CASHTAG, text, cashtag);
    }

    public RichTextCashtag withText(RichText text) {
        return new RichTextCashtag(type, text, cashtag);
    }

    public RichTextCashtag withCashtag(String cashtag) {
        return new RichTextCashtag(type, text, cashtag);
    }
}
