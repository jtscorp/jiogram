package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaAudio;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a music file, corresponding to the HTML tag &lt;audio&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockaudio">InputRichBlockAudio in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockAudio implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("audio")
    private final InputMediaAudio audio;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockAudio} instance.
     *
     * @param type Type of the block, always 'audio'
     * @param audio The audio. Caption is ignored.
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockAudio(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("audio") InputMediaAudio audio,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.audio = audio;
        this.caption = caption;
    }

    public static InputRichBlockAudio of(InputMediaAudio audio) {
        return new InputRichBlockAudio(InputRichBlockType.AUDIO, audio, null);
    }

    /**
     * Type of the block, always 'audio'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * The audio. Caption is ignored.
     */
    public InputMediaAudio audio() {
        return audio;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public InputRichBlockAudio withAudio(InputMediaAudio audio) {
        return new InputRichBlockAudio(type, audio, caption);
    }

    public InputRichBlockAudio withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockAudio(type, audio, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockAudio)) {
            return false;
        }
        InputRichBlockAudio that = (InputRichBlockAudio) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.audio, that.audio)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.audio, this.caption);
    }

    @Override
    public String toString() {
        return "InputRichBlockAudio[type=" + this.type
                + ", audio=" + this.audio
                + ", caption=" + this.caption
                + "]";
    }
}
