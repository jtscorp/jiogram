package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.Video;
import org.jspecify.annotations.Nullable;

/**
 * A block with a video, corresponding to the HTML tag &lt;video&gt;.
 *
 * @param type Type of the block, always 'video'
 * @param video The video
 * @param hasSpoiler True, if the media preview is covered by a spoiler animation
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockvideo">RichBlockVideo in the Bot API</a>
 */
public record RichBlockVideo(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("video") Video video,
    @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockVideo of(Video video) {
        return new RichBlockVideo(RichBlockType.VIDEO, video, null, null);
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
}
