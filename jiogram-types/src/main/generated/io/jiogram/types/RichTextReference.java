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
 * A reference.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextreference">RichTextReference in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextReference implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("name")
    private final String name;

    /**
     * Creates a new {@code RichTextReference} instance.
     *
     * @param type Type of the rich text, always 'reference'
     * @param text Text of the reference
     * @param name The name of the reference
     */
    @JsonCreator
    public RichTextReference(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("name") String name) {
        this.type = type;
        this.text = text;
        this.name = name;
    }

    public static RichTextReference of(RichText text, String name) {
        return new RichTextReference(RichTextType.REFERENCE, text, name);
    }

    /**
     * Type of the rich text, always 'reference'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * Text of the reference
     */
    public RichText text() {
        return text;
    }

    /**
     * The name of the reference
     */
    public String name() {
        return name;
    }

    public RichTextReference withText(RichText text) {
        return new RichTextReference(type, text, name);
    }

    public RichTextReference withName(String name) {
        return new RichTextReference(type, text, name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextReference)) {
            return false;
        }
        RichTextReference that = (RichTextReference) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.name);
    }

    @Override
    public String toString() {
        return "RichTextReference[type=" + this.type
                + ", text=" + this.text
                + ", name=" + this.name
                + "]";
    }
}
