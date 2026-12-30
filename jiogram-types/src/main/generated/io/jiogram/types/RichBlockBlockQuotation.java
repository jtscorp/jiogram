package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block quotation, corresponding to the HTML tag &lt;blockquote&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockblockquotation">RichBlockBlockQuotation in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockBlockQuotation implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("blocks")
    private final List<RichBlock> blocks;

    @JsonProperty("credit")
    private final @Nullable RichText credit;

    /**
     * Creates a new {@code RichBlockBlockQuotation} instance.
     *
     * @param type Type of the block, always 'blockquote'
     * @param blocks Content of the block
     * @param credit Credit of the block
     */
    @JsonCreator
    public RichBlockBlockQuotation(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("blocks") List<RichBlock> blocks,
            @JsonProperty("credit") @Nullable RichText credit) {
        this.type = type;
        this.blocks = blocks;
        this.credit = credit;
    }

    public static RichBlockBlockQuotation of(List<RichBlock> blocks) {
        return new RichBlockBlockQuotation(RichBlockType.BLOCKQUOTE, blocks, null);
    }

    /**
     * Type of the block, always 'blockquote'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Content of the block
     */
    public List<RichBlock> blocks() {
        return blocks;
    }

    /**
     * Credit of the block
     */
    public @Nullable RichText credit() {
        return credit;
    }

    public RichBlockBlockQuotation withBlocks(List<RichBlock> blocks) {
        return new RichBlockBlockQuotation(type, blocks, credit);
    }

    public RichBlockBlockQuotation withCredit(@Nullable RichText credit) {
        return new RichBlockBlockQuotation(type, blocks, credit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockBlockQuotation)) {
            return false;
        }
        RichBlockBlockQuotation that = (RichBlockBlockQuotation) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.blocks, that.blocks)
                && Objects.equals(this.credit, that.credit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.blocks, this.credit);
    }

    @Override
    public String toString() {
        return "RichBlockBlockQuotation[type=" + this.type
                + ", blocks=" + this.blocks
                + ", credit=" + this.credit
                + "]";
    }
}
