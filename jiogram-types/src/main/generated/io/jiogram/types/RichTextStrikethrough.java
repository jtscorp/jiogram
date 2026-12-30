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
 * A strikethrough text.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextstrikethrough">RichTextStrikethrough in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextStrikethrough implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichTextStrikethrough} instance.
     *
     * @param type Type of the rich text, always 'strikethrough'
     * @param text The text
     */
    @JsonCreator
    public RichTextStrikethrough(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichTextStrikethrough of(RichText text) {
        return new RichTextStrikethrough(RichTextType.STRIKETHROUGH, text);
    }

    /**
     * Type of the rich text, always 'strikethrough'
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

    public RichTextStrikethrough withText(RichText text) {
        return new RichTextStrikethrough(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextStrikethrough)) {
            return false;
        }
        RichTextStrikethrough that = (RichTextStrikethrough) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichTextStrikethrough[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
