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
 * An underlined text.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextunderline">RichTextUnderline in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextUnderline implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichTextUnderline} instance.
     *
     * @param type Type of the rich text, always 'underline'
     * @param text The text
     */
    @JsonCreator
    public RichTextUnderline(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichTextUnderline of(RichText text) {
        return new RichTextUnderline(RichTextType.UNDERLINE, text);
    }

    /**
     * Type of the rich text, always 'underline'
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

    public RichTextUnderline withText(RichText text) {
        return new RichTextUnderline(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextUnderline)) {
            return false;
        }
        RichTextUnderline that = (RichTextUnderline) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichTextUnderline[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
