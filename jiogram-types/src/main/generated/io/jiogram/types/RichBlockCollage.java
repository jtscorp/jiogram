package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A collage, corresponding to the custom HTML tag &lt;tg-collage&gt;.
 *
 * @param type Type of the block, always 'collage'
 * @param blocks Elements of the collage
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockcollage">RichBlockCollage in the Bot API</a>
 */
public record RichBlockCollage(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("blocks") List<RichBlock> blocks,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockCollage of(List<RichBlock> blocks) {
        return new RichBlockCollage(RichBlockType.COLLAGE, blocks, null);
    }

    public RichBlockCollage withBlocks(List<RichBlock> blocks) {
        return new RichBlockCollage(type, blocks, caption);
    }

    public RichBlockCollage withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockCollage(type, blocks, caption);
    }
}
