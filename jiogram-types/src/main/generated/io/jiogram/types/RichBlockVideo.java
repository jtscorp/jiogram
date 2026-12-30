package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.Video;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a video, corresponding to the HTML tag &lt;video&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockvideo">RichBlockVideo in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockVideo implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("video")
    private final Video video;

    @JsonProperty("has_spoiler")
    private final @Nullable Boolean hasSpoiler;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockVideo} instance.
     *
     * @param type Type of the block, always 'video'
     * @param video The video
     * @param hasSpoiler True, if the media preview is covered by a spoiler animation
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockVideo(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("video") Video video,
            @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.video = video;
        this.hasSpoiler = hasSpoiler;
        this.caption = caption;
    }

    public static RichBlockVideo of(Video video) {
        return new RichBlockVideo(RichBlockType.VIDEO, video, null, null);
    }

    /**
     * Type of the block, always 'video'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * The video
     */
    public Video video() {
        return video;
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

    public RichBlockVideo withVideo(Video video) {
        return new RichBlockVideo(type, video, hasSpoiler, caption);
    }

    public RichBlockVideo withHasSpoiler(@Nullable Boolean hasSpoiler) {
        return new RichBlockVideo(type, video, hasSpoiler, caption);
    }

    public RichBlockVideo withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockVideo(type, video, hasSpoiler, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockVideo)) {
            return false;
        }
        RichBlockVideo that = (RichBlockVideo) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.video, that.video)
                && Objects.equals(this.hasSpoiler, that.hasSpoiler)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.video, this.hasSpoiler, this.caption);
    }

    @Override
    public String toString() {
        return "RichBlockVideo[type=" + this.type
                + ", video=" + this.video
                + ", hasSpoiler=" + this.hasSpoiler
                + ", caption=" + this.caption
                + "]";
    }
}
