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
 * A text covered by a spoiler.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextspoiler">RichTextSpoiler in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextSpoiler implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichTextSpoiler} instance.
     *
     * @param type Type of the rich text, always 'spoiler'
     * @param text The text
     */
    @JsonCreator
    public RichTextSpoiler(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichTextSpoiler of(RichText text) {
        return new RichTextSpoiler(RichTextType.SPOILER, text);
    }

    /**
     * Type of the rich text, always 'spoiler'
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

    public RichTextSpoiler withText(RichText text) {
        return new RichTextSpoiler(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextSpoiler)) {
            return false;
        }
        RichTextSpoiler that = (RichTextSpoiler) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichTextSpoiler[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
