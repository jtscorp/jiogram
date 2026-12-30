package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaVideo;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a video, corresponding to the HTML tag &lt;video&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockvideo">InputRichBlockVideo in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockVideo implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("video")
    private final InputMediaVideo video;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockVideo} instance.
     *
     * @param type Type of the block, always 'video'
     * @param video The video. Caption is ignored.
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockVideo(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("video") InputMediaVideo video,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.video = video;
        this.caption = caption;
    }

    public static InputRichBlockVideo of(InputMediaVideo video) {
        return new InputRichBlockVideo(InputRichBlockType.VIDEO, video, null);
    }

    /**
     * Type of the block, always 'video'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * The video. Caption is ignored.
     */
    public InputMediaVideo video() {
        return video;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public InputRichBlockVideo withVideo(InputMediaVideo video) {
        return new InputRichBlockVideo(type, video, caption);
    }

    public InputRichBlockVideo withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockVideo(type, video, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockVideo)) {
            return false;
        }
        InputRichBlockVideo that = (InputRichBlockVideo) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.video, that.video)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.video, this.caption);
    }

    @Override
    public String toString() {
        return "InputRichBlockVideo[type=" + this.type
                + ", video=" + this.video
                + ", caption=" + this.caption
                + "]";
    }
}
