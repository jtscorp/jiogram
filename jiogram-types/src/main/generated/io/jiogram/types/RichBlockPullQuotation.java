package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A quotation with centered text, loosely corresponding to the HTML tag &lt;aside&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockpullquotation">RichBlockPullQuotation in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockPullQuotation implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("credit")
    private final @Nullable RichText credit;

    /**
     * Creates a new {@code RichBlockPullQuotation} instance.
     *
     * @param type Type of the block, always 'pullquote'
     * @param text Text of the block
     * @param credit Credit of the block
     */
    @JsonCreator
    public RichBlockPullQuotation(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("credit") @Nullable RichText credit) {
        this.type = type;
        this.text = text;
        this.credit = credit;
    }

    public static RichBlockPullQuotation of(RichText text) {
        return new RichBlockPullQuotation(RichBlockType.PULLQUOTE, text, null);
    }

    /**
     * Type of the block, always 'pullquote'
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
     * Credit of the block
     */
    public @Nullable RichText credit() {
        return credit;
    }

    public RichBlockPullQuotation withText(RichText text) {
        return new RichBlockPullQuotation(type, text, credit);
    }

    public RichBlockPullQuotation withCredit(@Nullable RichText credit) {
        return new RichBlockPullQuotation(type, text, credit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockPullQuotation)) {
            return false;
        }
        RichBlockPullQuotation that = (RichBlockPullQuotation) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.credit, that.credit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.credit);
    }

    @Override
    public String toString() {
        return "RichBlockPullQuotation[type=" + this.type
                + ", text=" + this.text
                + ", credit=" + this.credit
                + "]";
    }
}
