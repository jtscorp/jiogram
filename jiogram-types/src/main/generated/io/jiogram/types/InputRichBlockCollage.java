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
 * A collage, corresponding to the custom HTML tag &lt;tg-collage&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockcollage">InputRichBlockCollage in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockCollage implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("blocks")
    private final List<InputRichBlock> blocks;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockCollage} instance.
     *
     * @param type Type of the block, always 'collage'
     * @param blocks Elements of the collage
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockCollage(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("blocks") List<InputRichBlock> blocks,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.blocks = blocks;
        this.caption = caption;
    }

    public static InputRichBlockCollage of(List<InputRichBlock> blocks) {
        return new InputRichBlockCollage(InputRichBlockType.COLLAGE, blocks, null);
    }

    /**
     * Type of the block, always 'collage'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * Elements of the collage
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

    public InputRichBlockCollage withBlocks(List<InputRichBlock> blocks) {
        return new InputRichBlockCollage(type, blocks, caption);
    }

    public InputRichBlockCollage withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockCollage(type, blocks, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockCollage)) {
            return false;
        }
        InputRichBlockCollage that = (InputRichBlockCollage) o;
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
        return "InputRichBlockCollage[type=" + this.type
                + ", blocks=" + this.blocks
                + ", caption=" + this.caption
                + "]";
    }
}
