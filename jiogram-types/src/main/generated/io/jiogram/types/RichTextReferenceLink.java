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
 * A link to a reference.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextreferencelink">RichTextReferenceLink in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextReferenceLink implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("reference_name")
    private final String referenceName;

    /**
     * Creates a new {@code RichTextReferenceLink} instance.
     *
     * @param type Type of the rich text, always 'reference_link'
     * @param text The link text
     * @param referenceName The name of the reference
     */
    @JsonCreator
    public RichTextReferenceLink(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("reference_name") String referenceName) {
        this.type = type;
        this.text = text;
        this.referenceName = referenceName;
    }

    public static RichTextReferenceLink of(RichText text, String referenceName) {
        return new RichTextReferenceLink(RichTextType.REFERENCE_LINK, text, referenceName);
    }

    /**
     * Type of the rich text, always 'reference_link'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The link text
     */
    public RichText text() {
        return text;
    }

    /**
     * The name of the reference
     */
    public String referenceName() {
        return referenceName;
    }

    public RichTextReferenceLink withText(RichText text) {
        return new RichTextReferenceLink(type, text, referenceName);
    }

    public RichTextReferenceLink withReferenceName(String referenceName) {
        return new RichTextReferenceLink(type, text, referenceName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextReferenceLink)) {
            return false;
        }
        RichTextReferenceLink that = (RichTextReferenceLink) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.referenceName, that.referenceName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.referenceName);
    }

    @Override
    public String toString() {
        return "RichTextReferenceLink[type=" + this.type
                + ", text=" + this.text
                + ", referenceName=" + this.referenceName
                + "]";
    }
}
