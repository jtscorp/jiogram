package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;

/**
 * A section heading, corresponding to the HTML tags &lt;h1&gt;, &lt;h2&gt;, &lt;h3&gt;, &lt;h4&gt;,
 * &lt;h5&gt;, or &lt;h6&gt;.
 *
 * @param type Type of the block, always 'heading'
 * @param text Text of the block
 * @param size Relative size of the text font; 1-6, 1 is the largest, 6 is the smallest
 * @see <a href="https://core.telegram.org/bots/api#inputrichblocksectionheading">InputRichBlockSectionHeading in the Bot API</a>
 */
public record InputRichBlockSectionHeading(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("size") long size
) implements InputRichBlock {

    public static InputRichBlockSectionHeading of(RichText text, long size) {
        return new InputRichBlockSectionHeading(InputRichBlockType.HEADING, text, size);
    }

    public InputRichBlockSectionHeading withText(RichText text) {
        return new InputRichBlockSectionHeading(type, text, size);
    }

    public InputRichBlockSectionHeading withSize(long size) {
        return new InputRichBlockSectionHeading(type, text, size);
    }
}
