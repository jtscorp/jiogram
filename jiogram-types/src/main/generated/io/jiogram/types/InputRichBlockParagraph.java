package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;

/**
 * A text paragraph, corresponding to the HTML tag &lt;p&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockparagraph">InputRichBlockParagraph in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockParagraph implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code InputRichBlockParagraph} instance.
     *
     * @param type Type of the block, always 'paragraph'
     * @param text Text of the block
     */
    @JsonCreator
    public InputRichBlockParagraph(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static InputRichBlockParagraph of(RichText text) {
        return new InputRichBlockParagraph(InputRichBlockType.PARAGRAPH, text);
    }

    /**
     * Type of the block, always 'paragraph'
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

    public InputRichBlockParagraph withText(RichText text) {
        return new InputRichBlockParagraph(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockParagraph)) {
            return false;
        }
        InputRichBlockParagraph that = (InputRichBlockParagraph) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "InputRichBlockParagraph[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
