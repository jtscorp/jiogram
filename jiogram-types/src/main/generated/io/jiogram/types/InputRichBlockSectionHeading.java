package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;

/**
 * A section heading, corresponding to the HTML tags &lt;h1&gt;, &lt;h2&gt;, &lt;h3&gt;, &lt;h4&gt;,
 * &lt;h5&gt;, or &lt;h6&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblocksectionheading">InputRichBlockSectionHeading in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockSectionHeading implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("size")
    private final long size;

    /**
     * Creates a new {@code InputRichBlockSectionHeading} instance.
     *
     * @param type Type of the block, always 'heading'
     * @param text Text of the block
     * @param size Relative size of the text font; 1-6, 1 is the largest, 6 is the smallest
     */
    @JsonCreator
    public InputRichBlockSectionHeading(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("size") long size) {
        this.type = type;
        this.text = text;
        this.size = size;
    }

    public static InputRichBlockSectionHeading of(RichText text, long size) {
        return new InputRichBlockSectionHeading(InputRichBlockType.HEADING, text, size);
    }

    /**
     * Type of the block, always 'heading'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * Text of the block
     */
    public RichText text() {
        return text;
    }

    /**
     * Relative size of the text font; 1-6, 1 is the largest, 6 is the smallest
     */
    public long size() {
        return size;
    }

    public InputRichBlockSectionHeading withText(RichText text) {
        return new InputRichBlockSectionHeading(type, text, size);
    }

    public InputRichBlockSectionHeading withSize(long size) {
        return new InputRichBlockSectionHeading(type, text, size);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockSectionHeading)) {
            return false;
        }
        InputRichBlockSectionHeading that = (InputRichBlockSectionHeading) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && this.size == that.size;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.size);
    }

    @Override
    public String toString() {
        return "InputRichBlockSectionHeading[type=" + this.type
                + ", text=" + this.text
                + ", size=" + this.size
                + "]";
    }
}
