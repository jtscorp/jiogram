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
 * A marked text.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextmarked">RichTextMarked in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextMarked implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichTextMarked} instance.
     *
     * @param type Type of the rich text, always 'marked'
     * @param text The text
     */
    @JsonCreator
    public RichTextMarked(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichTextMarked of(RichText text) {
        return new RichTextMarked(RichTextType.MARKED, text);
    }

    /**
     * Type of the rich text, always 'marked'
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

    public RichTextMarked withText(RichText text) {
        return new RichTextMarked(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextMarked)) {
            return false;
        }
        RichTextMarked that = (RichTextMarked) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichTextMarked[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
