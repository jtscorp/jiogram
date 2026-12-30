package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaVoiceNote;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import org.jspecify.annotations.Nullable;

/**
 * A block with a voice note, corresponding to the HTML tag &lt;audio&gt;.
 *
 * @param type Type of the block, always 'voice_note'
 * @param voiceNote The voice note. Caption is ignored.
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockvoicenote">InputRichBlockVoiceNote in the Bot API</a>
 */
public record InputRichBlockVoiceNote(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("voice_note") InputMediaVoiceNote voiceNote,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockVoiceNote of(InputMediaVoiceNote voiceNote) {
        return new InputRichBlockVoiceNote(InputRichBlockType.VOICE_NOTE, voiceNote, null);
    }

    public InputRichBlockVoiceNote withVoiceNote(InputMediaVoiceNote voiceNote) {
        return new InputRichBlockVoiceNote(type, voiceNote, caption);
    }

    public InputRichBlockVoiceNote withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockVoiceNote(type, voiceNote, caption);
    }
}
