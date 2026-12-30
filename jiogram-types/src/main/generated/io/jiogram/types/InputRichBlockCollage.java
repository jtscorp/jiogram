package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A collage, corresponding to the custom HTML tag &lt;tg-collage&gt;.
 *
 * @param type Type of the block, always 'collage'
 * @param blocks Elements of the collage
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockcollage">InputRichBlockCollage in the Bot API</a>
 */
public record InputRichBlockCollage(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("blocks") List<InputRichBlock> blocks,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockCollage of(List<InputRichBlock> blocks) {
        return new InputRichBlockCollage(InputRichBlockType.COLLAGE, blocks, null);
    }

    public InputRichBlockCollage withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockCollage(type, blocks, caption);
    }

    public InputRichBlockCollage withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockCollage(type, blocks, caption);
    }
}
