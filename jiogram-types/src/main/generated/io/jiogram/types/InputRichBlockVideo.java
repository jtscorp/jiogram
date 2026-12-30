package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaVideo;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import org.jspecify.annotations.Nullable;

/**
 * A block with a video, corresponding to the HTML tag &lt;video&gt;.
 *
 * @param type Type of the block, always 'video'
 * @param video The video. Caption is ignored.
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockvideo">InputRichBlockVideo in the Bot API</a>
 */
public record InputRichBlockVideo(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("video") InputMediaVideo video,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockVideo of(InputMediaVideo video) {
        return new InputRichBlockVideo(InputRichBlockType.VIDEO, video, null);
    }

    public InputRichBlockVideo withVideo(InputMediaVideo video) {
        return new InputRichBlockVideo(type, video, caption);
    }

    public InputRichBlockVideo withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockVideo(type, video, caption);
    }
}
