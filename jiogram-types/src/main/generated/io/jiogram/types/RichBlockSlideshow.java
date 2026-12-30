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
 * A slideshow, corresponding to the custom HTML tag &lt;tg-slideshow&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockslideshow">RichBlockSlideshow in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockSlideshow implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("blocks")
    private final List<RichBlock> blocks;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockSlideshow} instance.
     *
     * @param type Type of the block, always 'slideshow'
     * @param blocks Elements of the slideshow
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockSlideshow(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("blocks") List<RichBlock> blocks,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.blocks = blocks;
        this.caption = caption;
    }

    public static RichBlockSlideshow of(List<RichBlock> blocks) {
        return new RichBlockSlideshow(RichBlockType.SLIDESHOW, blocks, null);
    }

    /**
     * Type of the block, always 'slideshow'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Elements of the slideshow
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

    public RichBlockSlideshow withBlocks(List<RichBlock> blocks) {
        return new RichBlockSlideshow(type, blocks, caption);
    }

    public RichBlockSlideshow withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockSlideshow(type, blocks, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockSlideshow)) {
            return false;
        }
        RichBlockSlideshow that = (RichBlockSlideshow) o;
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
        return "RichBlockSlideshow[type=" + this.type
                + ", blocks=" + this.blocks
                + ", caption=" + this.caption
                + "]";
    }
}
