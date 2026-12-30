package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * A mention by a username.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextmention">RichTextMention in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextMention implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("username")
    private final String username;

    /**
     * Creates a new {@code RichTextMention} instance.
     *
     * @param type Type of the rich text, always 'mention'
     * @param text The text
     * @param username The username
     */
    @JsonCreator
    public RichTextMention(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("username") String username) {
        this.type = type;
        this.text = text;
        this.username = username;
    }

    public static RichTextMention of(RichText text, String username) {
        return new RichTextMention(RichTextType.MENTION, text, username);
    }

    /**
     * Type of the rich text, always 'mention'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The text
     */
    public RichText text() {
        return text;
    }

    /**
     * The username
     */
    public String username() {
        return username;
    }

    public RichTextMention withText(RichText text) {
        return new RichTextMention(type, text, username);
    }

    public RichTextMention withUsername(String username) {
        return new RichTextMention(type, text, username);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextMention)) {
            return false;
        }
        RichTextMention that = (RichTextMention) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.username, that.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.username);
    }

    @Override
    public String toString() {
        return "RichTextMention[type=" + this.type
                + ", text=" + this.text
                + ", username=" + this.username
                + "]";
    }
}
