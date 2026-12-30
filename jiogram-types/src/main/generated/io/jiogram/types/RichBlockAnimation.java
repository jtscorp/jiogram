package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Animation;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with an animation, corresponding to the HTML tag &lt;video&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockanimation">RichBlockAnimation in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockAnimation implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("animation")
    private final Animation animation;

    @JsonProperty("has_spoiler")
    private final @Nullable Boolean hasSpoiler;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockAnimation} instance.
     *
     * @param type Type of the block, always 'animation'
     * @param animation The animation
     * @param hasSpoiler True, if the media preview is covered by a spoiler animation
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockAnimation(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("animation") Animation animation,
            @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.animation = animation;
        this.hasSpoiler = hasSpoiler;
        this.caption = caption;
    }

    public static RichBlockAnimation of(Animation animation) {
        return new RichBlockAnimation(RichBlockType.ANIMATION, animation, null, null);
    }

    /**
     * Type of the block, always 'animation'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * The animation
     */
    public Animation animation() {
        return animation;
    }

    /**
     * True, if the media preview is covered by a spoiler animation
     */
    public @Nullable Boolean hasSpoiler() {
        return hasSpoiler;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockAnimation)) {
            return false;
        }
        RichBlockAnimation that = (RichBlockAnimation) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.animation, that.animation)
                && Objects.equals(this.hasSpoiler, that.hasSpoiler)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.animation, this.hasSpoiler, this.caption);
    }

    @Override
    public String toString() {
        return "RichBlockAnimation[type=" + this.type
                + ", animation=" + this.animation
                + ", hasSpoiler=" + this.hasSpoiler
                + ", caption=" + this.caption
                + "]";
    }
}
