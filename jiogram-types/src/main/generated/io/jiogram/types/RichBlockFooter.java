package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;

/**
 * A footer, corresponding to the HTML tag &lt;footer&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockfooter">RichBlockFooter in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockFooter implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichBlockFooter} instance.
     *
     * @param type Type of the block, always 'footer'
     * @param text Text of the block
     */
    @JsonCreator
    public RichBlockFooter(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichBlockFooter of(RichText text) {
        return new RichBlockFooter(RichBlockType.FOOTER, text);
    }

    /**
     * Type of the block, always 'footer'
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

    public RichBlockFooter withText(RichText text) {
        return new RichBlockFooter(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockFooter)) {
            return false;
        }
        RichBlockFooter that = (RichBlockFooter) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichBlockFooter[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
