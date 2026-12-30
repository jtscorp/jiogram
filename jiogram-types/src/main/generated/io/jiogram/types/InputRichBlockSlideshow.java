package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A slideshow, corresponding to the custom HTML tag &lt;tg-slideshow&gt;.
 *
 * @param type Type of the block, always 'slideshow'
 * @param blocks Elements of the slideshow
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockslideshow">InputRichBlockSlideshow in the Bot API</a>
 */
public record InputRichBlockSlideshow(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("blocks") List<InputRichBlock> blocks,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockSlideshow of(List<InputRichBlock> blocks) {
        return new InputRichBlockSlideshow(InputRichBlockType.SLIDESHOW, blocks, null);
    }

    public InputRichBlockSlideshow withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockSlideshow(type, blocks, caption);
    }

    public InputRichBlockSlideshow withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockSlideshow(type, blocks, caption);
    }
}
