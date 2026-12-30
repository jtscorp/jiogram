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
 * A monowidth text.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextcode">RichTextCode in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextCode implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichTextCode} instance.
     *
     * @param type Type of the rich text, always 'code'
     * @param text The text
     */
    @JsonCreator
    public RichTextCode(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichTextCode of(RichText text) {
        return new RichTextCode(RichTextType.CODE, text);
    }

    /**
     * Type of the rich text, always 'code'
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

    public RichTextCode withText(RichText text) {
        return new RichTextCode(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextCode)) {
            return false;
        }
        RichTextCode that = (RichTextCode) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichTextCode[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
