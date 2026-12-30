package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;

/**
 * A section heading, corresponding to the HTML tags &lt;h1&gt;, &lt;h2&gt;, &lt;h3&gt;, &lt;h4&gt;,
 * &lt;h5&gt;, or &lt;h6&gt;.
 *
 * @param type Type of the block, always 'heading'
 * @param text Text of the block
 * @param size Relative size of the text font; 1-6, 1 is the largest, 6 is the smallest
 * @see <a href="https://core.telegram.org/bots/api#richblocksectionheading">RichBlockSectionHeading in the Bot API</a>
 */
public record RichBlockSectionHeading(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("size") long size
) implements RichBlock {

    public static RichBlockSectionHeading of(RichText text, long size) {
        return new RichBlockSectionHeading(RichBlockType.HEADING, text, size);
    }

    public RichBlockSectionHeading withText(RichText text) {
        return new RichBlockSectionHeading(type, text, size);
    }

    public RichBlockSectionHeading withSize(long size) {
        return new RichBlockSectionHeading(type, text, size);
    }
}
