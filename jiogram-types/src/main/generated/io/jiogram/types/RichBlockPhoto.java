package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.PhotoSize;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a photo, corresponding to the HTML tag &lt;img&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockphoto">RichBlockPhoto in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockPhoto implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("photo")
    private final List<PhotoSize> photo;

    @JsonProperty("has_spoiler")
    private final @Nullable Boolean hasSpoiler;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockPhoto} instance.
     *
     * @param type Type of the block, always 'photo'
     * @param photo Available sizes of the photo
     * @param hasSpoiler True, if the media preview is covered by a spoiler animation
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockPhoto(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("photo") List<PhotoSize> photo,
            @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.photo = photo;
        this.hasSpoiler = hasSpoiler;
        this.caption = caption;
    }

    public static RichBlockPhoto of(List<PhotoSize> photo) {
        return new RichBlockPhoto(RichBlockType.PHOTO, photo, null, null);
    }

    /**
     * Type of the block, always 'photo'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Available sizes of the photo
     */
    public List<PhotoSize> photo() {
        return photo;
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

    public RichBlockPhoto withPhoto(List<PhotoSize> photo) {
        return new RichBlockPhoto(type, photo, hasSpoiler, caption);
    }

    public RichBlockPhoto withHasSpoiler(@Nullable Boolean hasSpoiler) {
        return new RichBlockPhoto(type, photo, hasSpoiler, caption);
    }

    public RichBlockPhoto withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockPhoto(type, photo, hasSpoiler, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockPhoto)) {
            return false;
        }
        RichBlockPhoto that = (RichBlockPhoto) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.photo, that.photo)
                && Objects.equals(this.hasSpoiler, that.hasSpoiler)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.photo, this.hasSpoiler, this.caption);
    }

    @Override
    public String toString() {
        return "RichBlockPhoto[type=" + this.type
                + ", photo=" + this.photo
                + ", hasSpoiler=" + this.hasSpoiler
                + ", caption=" + this.caption
                + "]";
    }
}
