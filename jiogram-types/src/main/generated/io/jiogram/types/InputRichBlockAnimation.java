package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaAnimation;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import org.jspecify.annotations.Nullable;

/**
 * A block with an animation, corresponding to the HTML tag &lt;video&gt;.
 *
 * @param type Type of the block, always 'animation'
 * @param animation The animation. Caption is ignored.
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockanimation">InputRichBlockAnimation in the Bot API</a>
 */
public record InputRichBlockAnimation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("animation") InputMediaAnimation animation,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockAnimation of(InputMediaAnimation animation) {
        return new InputRichBlockAnimation(InputRichBlockType.ANIMATION, animation, null);
    }

    public InputRichBlockAnimation withAnimation(InputMediaAnimation animation) {
        return new InputRichBlockAnimation(type, animation, caption);
    }

    public InputRichBlockAnimation withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockAnimation(type, animation, caption);
    }
}
