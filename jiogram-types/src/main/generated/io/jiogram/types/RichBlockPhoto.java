package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.PhotoSize;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A block with a photo, corresponding to the HTML tag &lt;img&gt;.
 *
 * @param type Type of the block, always 'photo'
 * @param photo Available sizes of the photo
 * @param hasSpoiler True, if the media preview is covered by a spoiler animation
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockphoto">RichBlockPhoto in the Bot API</a>
 */
public record RichBlockPhoto(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("photo") List<PhotoSize> photo,
    @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockPhoto of(List<PhotoSize> photo) {
        return new RichBlockPhoto(RichBlockType.PHOTO, photo, null, null);
    }

    public RichBlockPhoto withPhoto(List<PhotoSize> photo) {
        return new RichBlockPhoto(type, photo, hasSpoiler, caption);
    }

    public RichBlockPhoto withHasSpoiler(@Nullable Boolean hasSpoiler) {
        return new RichBlockPhoto(type, photo, hasSpoiler, caption);
    }

    public RichBlockPhoto withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockPhoto(type, photo, hasSpoiler, caption);
    }
}
