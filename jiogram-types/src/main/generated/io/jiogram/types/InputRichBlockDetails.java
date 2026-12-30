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
 * An expandable block for details disclosure, corresponding to the HTML tag &lt;details&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockdetails">InputRichBlockDetails in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockDetails implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("summary")
    private final RichText summary;

    @JsonProperty("blocks")
    private final List<InputRichBlock> blocks;

    @JsonProperty("is_open")
    private final @Nullable Boolean isOpen;

    /**
     * Creates a new {@code InputRichBlockDetails} instance.
     *
     * @param type Type of the block, always 'details'
     * @param summary Always shown summary of the block
     * @param blocks Content of the block
     * @param isOpen Pass True if the content of the block is visible by default
     */
    @JsonCreator
    public InputRichBlockDetails(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("summary") RichText summary,
            @JsonProperty("blocks") List<InputRichBlock> blocks,
            @JsonProperty("is_open") @Nullable Boolean isOpen) {
        this.type = type;
        this.summary = summary;
        this.blocks = blocks;
        this.isOpen = isOpen;
    }

    public static InputRichBlockDetails of(RichText summary, List<InputRichBlock> blocks) {
        return new InputRichBlockDetails(InputRichBlockType.DETAILS, summary, blocks, null);
    }

    /**
     * Type of the block, always 'details'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * Always shown summary of the block
     */
    public RichText summary() {
        return summary;
    }

    /**
     * Content of the block
     */
    public List<InputRichBlock> blocks() {
        return blocks;
    }

    /**
     * Pass True if the content of the block is visible by default
     */
    public @Nullable Boolean isOpen() {
        return isOpen;
    }

    public InputRichBlockDetails withSummary(RichText summary) {
        return new InputRichBlockDetails(type, summary, blocks, isOpen);
    }

    public InputRichBlockDetails withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockDetails(type, summary, blocks, isOpen);
    }

    public InputRichBlockDetails withIsOpen(@Nullable Boolean isOpen) {
        return new InputRichBlockDetails(type, summary, blocks, isOpen);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockDetails)) {
            return false;
        }
        InputRichBlockDetails that = (InputRichBlockDetails) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.summary, that.summary)
                && Objects.equals(this.blocks, that.blocks)
                && Objects.equals(this.isOpen, that.isOpen);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.summary, this.blocks, this.isOpen);
    }

    @Override
    public String toString() {
        return "InputRichBlockDetails[type=" + this.type
                + ", summary=" + this.summary
                + ", blocks=" + this.blocks
                + ", isOpen=" + this.isOpen
                + "]";
    }
}
