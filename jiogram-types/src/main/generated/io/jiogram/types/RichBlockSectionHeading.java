package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;

/**
 * A section heading, corresponding to the HTML tags &lt;h1&gt;, &lt;h2&gt;, &lt;h3&gt;, &lt;h4&gt;,
 * &lt;h5&gt;, or &lt;h6&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblocksectionheading">RichBlockSectionHeading in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockSectionHeading implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("size")
    private final long size;

    /**
     * Creates a new {@code RichBlockSectionHeading} instance.
     *
     * @param type Type of the block, always 'heading'
     * @param text Text of the block
     * @param size Relative size of the text font; 1-6, 1 is the largest, 6 is the smallest
     */
    @JsonCreator
    public RichBlockSectionHeading(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("size") long size) {
        this.type = type;
        this.text = text;
        this.size = size;
    }

    public static RichBlockSectionHeading of(RichText text, long size) {
        return new RichBlockSectionHeading(RichBlockType.HEADING, text, size);
    }

    /**
     * Type of the block, always 'heading'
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

    /**
     * Relative size of the text font; 1-6, 1 is the largest, 6 is the smallest
     */
    public long size() {
        return size;
    }

    public RichBlockSectionHeading withText(RichText text) {
        return new RichBlockSectionHeading(type, text, size);
    }

    public RichBlockSectionHeading withSize(long size) {
        return new RichBlockSectionHeading(type, text, size);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockSectionHeading)) {
            return false;
        }
        RichBlockSectionHeading that = (RichBlockSectionHeading) o;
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
        return "RichBlockSectionHeading[type=" + this.type
                + ", text=" + this.text
                + ", size=" + this.size
                + "]";
    }
}
