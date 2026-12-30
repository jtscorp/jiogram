package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;

/**
 * A footer, corresponding to the HTML tag &lt;footer&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockfooter">InputRichBlockFooter in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockFooter implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code InputRichBlockFooter} instance.
     *
     * @param type Type of the block, always 'footer'
     * @param text Text of the block
     */
    @JsonCreator
    public InputRichBlockFooter(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static InputRichBlockFooter of(RichText text) {
        return new InputRichBlockFooter(InputRichBlockType.FOOTER, text);
    }

    /**
     * Type of the block, always 'footer'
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

    public InputRichBlockFooter withText(RichText text) {
        return new InputRichBlockFooter(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockFooter)) {
            return false;
        }
        InputRichBlockFooter that = (InputRichBlockFooter) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "InputRichBlockFooter[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
