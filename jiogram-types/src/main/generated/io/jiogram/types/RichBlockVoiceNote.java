package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.Voice;
import org.jspecify.annotations.Nullable;

/**
 * A block with a voice note, corresponding to the HTML tag &lt;audio&gt;.
 *
 * @param type Type of the block, always 'voice_note'
 * @param voiceNote The voice note
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockvoicenote">RichBlockVoiceNote in the Bot API</a>
 */
public record RichBlockVoiceNote(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("voice_note") Voice voiceNote,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockVoiceNote of(Voice voiceNote) {
        return new RichBlockVoiceNote(RichBlockType.VOICE_NOTE, voiceNote, null);
    }

    public RichBlockVoiceNote withVoiceNote(Voice voiceNote) {
        return new RichBlockVoiceNote(type, voiceNote, caption);
    }

    public RichBlockVoiceNote withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockVoiceNote(type, voiceNote, caption);
    }
}
