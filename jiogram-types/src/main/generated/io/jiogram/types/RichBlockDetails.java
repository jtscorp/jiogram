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
 * An expandable block for details disclosure, corresponding to the HTML tag &lt;details&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockdetails">RichBlockDetails in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockDetails implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("summary")
    private final RichText summary;

    @JsonProperty("blocks")
    private final List<RichBlock> blocks;

    @JsonProperty("is_open")
    private final @Nullable Boolean isOpen;

    /**
     * Creates a new {@code RichBlockDetails} instance.
     *
     * @param type Type of the block, always 'details'
     * @param summary Always shown summary of the block
     * @param blocks Content of the block
     * @param isOpen True, if the content of the block is visible by default
     */
    @JsonCreator
    public RichBlockDetails(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("summary") RichText summary,
            @JsonProperty("blocks") List<RichBlock> blocks,
            @JsonProperty("is_open") @Nullable Boolean isOpen) {
        this.type = type;
        this.summary = summary;
        this.blocks = blocks;
        this.isOpen = isOpen;
    }

    public static RichBlockDetails of(RichText summary, List<RichBlock> blocks) {
        return new RichBlockDetails(RichBlockType.DETAILS, summary, blocks, null);
    }

    /**
     * Type of the block, always 'details'
     */
    public RichBlockType type() {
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
    public List<RichBlock> blocks() {
        return blocks;
    }

    /**
     * True, if the content of the block is visible by default
     */
    public @Nullable Boolean isOpen() {
        return isOpen;
    }

    public RichBlockDetails withSummary(RichText summary) {
        return new RichBlockDetails(type, summary, blocks, isOpen);
    }

    public RichBlockDetails withBlocks(List<RichBlock> blocks) {
        return new RichBlockDetails(type, summary, blocks, isOpen);
    }

    public RichBlockDetails withIsOpen(@Nullable Boolean isOpen) {
        return new RichBlockDetails(type, summary, blocks, isOpen);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockDetails)) {
            return false;
        }
        RichBlockDetails that = (RichBlockDetails) o;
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
        return "RichBlockDetails[type=" + this.type
                + ", summary=" + this.summary
                + ", blocks=" + this.blocks
                + ", isOpen=" + this.isOpen
                + "]";
    }
}
