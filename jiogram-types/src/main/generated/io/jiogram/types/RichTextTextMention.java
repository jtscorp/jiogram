package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import io.jiogram.types.User;
import java.util.Objects;

/**
 * A mention of a Telegram user by their identifier.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtexttextmention">RichTextTextMention in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextTextMention implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("user")
    private final User user;

    /**
     * Creates a new {@code RichTextTextMention} instance.
     *
     * @param type Type of the rich text, always 'text_mention'
     * @param text The text
     * @param user The mentioned user
     */
    @JsonCreator
    public RichTextTextMention(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("user") User user) {
        this.type = type;
        this.text = text;
        this.user = user;
    }

    public static RichTextTextMention of(RichText text, User user) {
        return new RichTextTextMention(RichTextType.TEXT_MENTION, text, user);
    }

    /**
     * Type of the rich text, always 'text_mention'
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
     * The mentioned user
     */
    public User user() {
        return user;
    }

    public RichTextTextMention withText(RichText text) {
        return new RichTextTextMention(type, text, user);
    }

    public RichTextTextMention withUser(User user) {
        return new RichTextTextMention(type, text, user);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextTextMention)) {
            return false;
        }
        RichTextTextMention that = (RichTextTextMention) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.user, that.user);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.user);
    }

    @Override
    public String toString() {
        return "RichTextTextMention[type=" + this.type
                + ", text=" + this.text
                + ", user=" + this.user
                + "]";
    }
}
