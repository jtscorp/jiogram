package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaPhoto;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a photo, corresponding to the HTML tag &lt;img&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockphoto">InputRichBlockPhoto in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockPhoto implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("photo")
    private final InputMediaPhoto photo;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockPhoto} instance.
     *
     * @param type Type of the block, always 'photo'
     * @param photo The photo. Caption is ignored.
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockPhoto(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("photo") InputMediaPhoto photo,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.photo = photo;
        this.caption = caption;
    }

    public static InputRichBlockPhoto of(InputMediaPhoto photo) {
        return new InputRichBlockPhoto(InputRichBlockType.PHOTO, photo, null);
    }

    /**
     * Type of the block, always 'photo'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * The photo. Caption is ignored.
     */
    public InputMediaPhoto photo() {
        return photo;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public InputRichBlockPhoto withPhoto(InputMediaPhoto photo) {
        return new InputRichBlockPhoto(type, photo, caption);
    }

    public InputRichBlockPhoto withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockPhoto(type, photo, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockPhoto)) {
            return false;
        }
        InputRichBlockPhoto that = (InputRichBlockPhoto) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.photo, that.photo)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.photo, this.caption);
    }

    @Override
    public String toString() {
        return "InputRichBlockPhoto[type=" + this.type
                + ", photo=" + this.photo
                + ", caption=" + this.caption
                + "]";
    }
}
