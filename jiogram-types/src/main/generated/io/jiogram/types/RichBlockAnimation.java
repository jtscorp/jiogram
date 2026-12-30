package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Animation;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import org.jspecify.annotations.Nullable;

/**
 * A block with an animation, corresponding to the HTML tag &lt;video&gt;.
 *
 * @param type Type of the block, always 'animation'
 * @param animation The animation
 * @param hasSpoiler True, if the media preview is covered by a spoiler animation
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockanimation">RichBlockAnimation in the Bot API</a>
 */
public record RichBlockAnimation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("animation") Animation animation,
    @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockAnimation of(Animation animation) {
        return new RichBlockAnimation(RichBlockType.ANIMATION, animation, null, null);
    }

    public RichBlockAnimation withAnimation(Animation animation) {
        return new RichBlockAnimation(type, animation, hasSpoiler, caption);
    }

    public RichBlockAnimation withHasSpoiler(@Nullable Boolean hasSpoiler) {
        return new RichBlockAnimation(type, animation, hasSpoiler, caption);
    }

    public RichBlockAnimation withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockAnimation(type, animation, hasSpoiler, caption);
    }
}
