package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A slideshow, corresponding to the custom HTML tag &lt;tg-slideshow&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockslideshow">InputRichBlockSlideshow in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockSlideshow implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("blocks")
    private final List<InputRichBlock> blocks;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockSlideshow} instance.
     *
     * @param type Type of the block, always 'slideshow'
     * @param blocks Elements of the slideshow
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockSlideshow(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("blocks") List<InputRichBlock> blocks,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.blocks = blocks;
        this.caption = caption;
    }

    public static InputRichBlockSlideshow of(List<InputRichBlock> blocks) {
        return new InputRichBlockSlideshow(InputRichBlockType.SLIDESHOW, blocks, null);
    }

    /**
     * Type of the block, always 'slideshow'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * Elements of the slideshow
     */
    public List<InputRichBlock> blocks() {
        return blocks;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public InputRichBlockSlideshow withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockSlideshow(type, blocks, caption);
    }

    public InputRichBlockSlideshow withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockSlideshow(type, blocks, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockSlideshow)) {
            return false;
        }
        InputRichBlockSlideshow that = (InputRichBlockSlideshow) o;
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
        return "InputRichBlockSlideshow[type=" + this.type
                + ", blocks=" + this.blocks
                + ", caption=" + this.caption
                + "]";
    }
}
