package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Audio;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a music file, corresponding to the HTML tag &lt;audio&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockaudio">RichBlockAudio in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockAudio implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("audio")
    private final Audio audio;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockAudio} instance.
     *
     * @param type Type of the block, always 'audio'
     * @param audio The audio
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockAudio(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("audio") Audio audio,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.audio = audio;
        this.caption = caption;
    }

    public static RichBlockAudio of(Audio audio) {
        return new RichBlockAudio(RichBlockType.AUDIO, audio, null);
    }

    /**
     * Type of the block, always 'audio'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * The audio
     */
    public Audio audio() {
        return audio;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public RichBlockAudio withAudio(Audio audio) {
        return new RichBlockAudio(type, audio, caption);
    }

    public RichBlockAudio withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockAudio(type, audio, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockAudio)) {
            return false;
        }
        RichBlockAudio that = (RichBlockAudio) o;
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
        return "RichBlockAudio[type=" + this.type
                + ", audio=" + this.audio
                + ", caption=" + this.caption
                + "]";
    }
}
