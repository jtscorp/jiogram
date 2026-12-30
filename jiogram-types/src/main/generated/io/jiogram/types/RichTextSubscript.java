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
 * A subscript text.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextsubscript">RichTextSubscript in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextSubscript implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichTextSubscript} instance.
     *
     * @param type Type of the rich text, always 'subscript'
     * @param text The text
     */
    @JsonCreator
    public RichTextSubscript(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichTextSubscript of(RichText text) {
        return new RichTextSubscript(RichTextType.SUBSCRIPT, text);
    }

    /**
     * Type of the rich text, always 'subscript'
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

    public RichTextSubscript withText(RichText text) {
        return new RichTextSubscript(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextSubscript)) {
            return false;
        }
        RichTextSubscript that = (RichTextSubscript) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichTextSubscript[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
