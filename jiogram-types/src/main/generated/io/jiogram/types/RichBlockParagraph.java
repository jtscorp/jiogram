package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;

/**
 * A text paragraph, corresponding to the HTML tag &lt;p&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockparagraph">RichBlockParagraph in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockParagraph implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichBlockParagraph} instance.
     *
     * @param type Type of the block, always 'paragraph'
     * @param text Text of the block
     */
    @JsonCreator
    public RichBlockParagraph(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichBlockParagraph of(RichText text) {
        return new RichBlockParagraph(RichBlockType.PARAGRAPH, text);
    }

    /**
     * Type of the block, always 'paragraph'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Text of the block
     */
    public RichText text() {
        return text;
    }

    public RichBlockParagraph withText(RichText text) {
        return new RichBlockParagraph(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockParagraph)) {
            return false;
        }
        RichBlockParagraph that = (RichBlockParagraph) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichBlockParagraph[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
