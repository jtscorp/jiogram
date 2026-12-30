package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block quotation, corresponding to the HTML tag &lt;blockquote&gt; with custom attribute
 * "expandable".
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockexpandableblockquotation">InputRichBlockExpandableBlockQuotation in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockExpandableBlockQuotation implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("blocks")
    private final List<InputRichBlock> blocks;

    @JsonProperty("credit")
    private final @Nullable RichText credit;

    /**
     * Creates a new {@code InputRichBlockExpandableBlockQuotation} instance.
     *
     * @param type Type of the block, always 'expandable_blockquote'
     * @param blocks Content of the block
     * @param credit Credit of the block
     */
    @JsonCreator
    public InputRichBlockExpandableBlockQuotation(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("blocks") List<InputRichBlock> blocks,
            @JsonProperty("credit") @Nullable RichText credit) {
        this.type = type;
        this.blocks = blocks;
        this.credit = credit;
    }

    public static InputRichBlockExpandableBlockQuotation of(List<InputRichBlock> blocks) {
        return new InputRichBlockExpandableBlockQuotation(InputRichBlockType.EXPANDABLE_BLOCKQUOTE, blocks, null);
    }

    /**
     * Type of the block, always 'expandable_blockquote'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * Content of the block
     */
    public List<InputRichBlock> blocks() {
        return blocks;
    }

    /**
     * Credit of the block
     */
    public @Nullable RichText credit() {
        return credit;
    }

    public InputRichBlockExpandableBlockQuotation withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockExpandableBlockQuotation(type, blocks, credit);
    }

    public InputRichBlockExpandableBlockQuotation withCredit(@Nullable RichText credit) {
        return new InputRichBlockExpandableBlockQuotation(type, blocks, credit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockExpandableBlockQuotation)) {
            return false;
        }
        InputRichBlockExpandableBlockQuotation that = (InputRichBlockExpandableBlockQuotation) o;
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
        return "InputRichBlockExpandableBlockQuotation[type=" + this.type
                + ", blocks=" + this.blocks
                + ", credit=" + this.credit
                + "]";
    }
}
