package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import io.jiogram.types.User;

/**
 * A mention of a Telegram user by their identifier.
 *
 * @param type Type of the rich text, always 'text_mention'
 * @param text The text
 * @param user The mentioned user
 * @see <a href="https://core.telegram.org/bots/api#richtexttextmention">RichTextTextMention in the Bot API</a>
 */
@JsonDeserialize
public record RichTextTextMention(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("user") User user
) implements RichText {

    public static RichTextTextMention of(RichText text, User user) {
        return new RichTextTextMention(RichTextType.TEXT_MENTION, text, user);
    }

    public RichTextTextMention withText(RichText text) {
        return new RichTextTextMention(type, text, user);
    }

    public RichTextTextMention withUser(User user) {
        return new RichTextTextMention(type, text, user);
    }
}
