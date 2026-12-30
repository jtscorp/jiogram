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
 * A superscript text.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextsuperscript">RichTextSuperscript in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextSuperscript implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichTextSuperscript} instance.
     *
     * @param type Type of the rich text, always 'superscript'
     * @param text The text
     */
    @JsonCreator
    public RichTextSuperscript(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichTextSuperscript of(RichText text) {
        return new RichTextSuperscript(RichTextType.SUPERSCRIPT, text);
    }

    /**
     * Type of the rich text, always 'superscript'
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

    public RichTextSuperscript withText(RichText text) {
        return new RichTextSuperscript(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextSuperscript)) {
            return false;
        }
        RichTextSuperscript that = (RichTextSuperscript) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichTextSuperscript[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
