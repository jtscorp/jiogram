package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A mention by a username.
 *
 * @param type Type of the rich text, always 'mention'
 * @param text The text
 * @param username The username
 * @see <a href="https://core.telegram.org/bots/api#richtextmention">RichTextMention in the Bot API</a>
 */
@JsonDeserialize
public record RichTextMention(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("username") String username
) implements RichText {

    public static RichTextMention of(RichText text, String username) {
        return new RichTextMention(RichTextType.MENTION, text, username);
    }

    public RichTextMention withText(RichText text) {
        return new RichTextMention(type, text, username);
    }

    public RichTextMention withUsername(String username) {
        return new RichTextMention(type, text, username);
    }
}
