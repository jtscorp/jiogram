package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A collage, corresponding to the custom HTML tag &lt;tg-collage&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockcollage">RichBlockCollage in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockCollage implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("blocks")
    private final List<RichBlock> blocks;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockCollage} instance.
     *
     * @param type Type of the block, always 'collage'
     * @param blocks Elements of the collage
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockCollage(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("blocks") List<RichBlock> blocks,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.blocks = blocks;
        this.caption = caption;
    }

    public static RichBlockCollage of(List<RichBlock> blocks) {
        return new RichBlockCollage(RichBlockType.COLLAGE, blocks, null);
    }

    /**
     * Type of the block, always 'collage'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Elements of the collage
     */
    public List<RichBlock> blocks() {
        return blocks;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public RichBlockCollage withBlocks(List<RichBlock> blocks) {
        return new RichBlockCollage(type, blocks, caption);
    }

    public RichBlockCollage withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockCollage(type, blocks, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockCollage)) {
            return false;
        }
        RichBlockCollage that = (RichBlockCollage) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.blocks, that.blocks)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.blocks, this.caption);
    }

    @Override
    public String toString() {
        return "RichBlockCollage[type=" + this.type
                + ", blocks=" + this.blocks
                + ", caption=" + this.caption
                + "]";
    }
}
