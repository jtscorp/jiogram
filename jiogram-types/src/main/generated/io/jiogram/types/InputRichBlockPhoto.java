package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaPhoto;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import org.jspecify.annotations.Nullable;

/**
 * A block with a photo, corresponding to the HTML tag &lt;img&gt;.
 *
 * @param type Type of the block, always 'photo'
 * @param photo The photo. Caption is ignored.
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockphoto">InputRichBlockPhoto in the Bot API</a>
 */
public record InputRichBlockPhoto(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("photo") InputMediaPhoto photo,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockPhoto of(InputMediaPhoto photo) {
        return new InputRichBlockPhoto(InputRichBlockType.PHOTO, photo, null);
    }

    public InputRichBlockPhoto withPhoto(InputMediaPhoto photo) {
        return new InputRichBlockPhoto(type, photo, caption);
    }

    public InputRichBlockPhoto withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockPhoto(type, photo, caption);
    }
}
