package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Audio;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import org.jspecify.annotations.Nullable;

/**
 * A block with a music file, corresponding to the HTML tag &lt;audio&gt;.
 *
 * @param type Type of the block, always 'audio'
 * @param audio The audio
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockaudio">RichBlockAudio in the Bot API</a>
 */
public record RichBlockAudio(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("audio") Audio audio,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockAudio of(Audio audio) {
        return new RichBlockAudio(RichBlockType.AUDIO, audio, null);
    }

    public RichBlockAudio withAudio(Audio audio) {
        return new RichBlockAudio(type, audio, caption);
    }

    public RichBlockAudio withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockAudio(type, audio, caption);
    }
}
