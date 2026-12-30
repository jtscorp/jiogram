package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaAudio;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import org.jspecify.annotations.Nullable;

/**
 * A block with a music file, corresponding to the HTML tag &lt;audio&gt;.
 *
 * @param type Type of the block, always 'audio'
 * @param audio The audio. Caption is ignored.
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockaudio">InputRichBlockAudio in the Bot API</a>
 */
public record InputRichBlockAudio(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("audio") InputMediaAudio audio,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockAudio of(InputMediaAudio audio) {
        return new InputRichBlockAudio(InputRichBlockType.AUDIO, audio, null);
    }

    public InputRichBlockAudio withAudio(InputMediaAudio audio) {
        return new InputRichBlockAudio(type, audio, caption);
    }

    public InputRichBlockAudio withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockAudio(type, audio, caption);
    }
}
