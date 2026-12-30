package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaAnimation;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with an animation, corresponding to the HTML tag &lt;video&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockanimation">InputRichBlockAnimation in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockAnimation implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("animation")
    private final InputMediaAnimation animation;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockAnimation} instance.
     *
     * @param type Type of the block, always 'animation'
     * @param animation The animation. Caption is ignored.
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockAnimation(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("animation") InputMediaAnimation animation,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.animation = animation;
        this.caption = caption;
    }

    public static InputRichBlockAnimation of(InputMediaAnimation animation) {
        return new InputRichBlockAnimation(InputRichBlockType.ANIMATION, animation, null);
    }

    /**
     * Type of the block, always 'animation'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * The animation. Caption is ignored.
     */
    public InputMediaAnimation animation() {
        return animation;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public InputRichBlockAnimation withAnimation(InputMediaAnimation animation) {
        return new InputRichBlockAnimation(type, animation, caption);
    }

    public InputRichBlockAnimation withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockAnimation(type, animation, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockAnimation)) {
            return false;
        }
        InputRichBlockAnimation that = (InputRichBlockAnimation) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.animation, that.animation)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.animation, this.caption);
    }

    @Override
    public String toString() {
        return "InputRichBlockAnimation[type=" + this.type
                + ", animation=" + this.animation
                + ", caption=" + this.caption
                + "]";
    }
}
