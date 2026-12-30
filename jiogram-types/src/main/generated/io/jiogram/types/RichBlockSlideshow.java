package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A slideshow, corresponding to the custom HTML tag &lt;tg-slideshow&gt;.
 *
 * @param type Type of the block, always 'slideshow'
 * @param blocks Elements of the slideshow
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockslideshow">RichBlockSlideshow in the Bot API</a>
 */
public record RichBlockSlideshow(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("blocks") List<RichBlock> blocks,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockSlideshow of(List<RichBlock> blocks) {
        return new RichBlockSlideshow(RichBlockType.SLIDESHOW, blocks, null);
    }

    public RichBlockSlideshow withBlocks(List<RichBlock> blocks) {
        return new RichBlockSlideshow(type, blocks, caption);
    }

    public RichBlockSlideshow withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockSlideshow(type, blocks, caption);
    }
}
