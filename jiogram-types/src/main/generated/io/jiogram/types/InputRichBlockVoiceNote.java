package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaVoiceNote;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a voice note, corresponding to the HTML tag &lt;audio&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockvoicenote">InputRichBlockVoiceNote in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockVoiceNote implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("voice_note")
    private final InputMediaVoiceNote voiceNote;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockVoiceNote} instance.
     *
     * @param type Type of the block, always 'voice_note'
     * @param voiceNote The voice note. Caption is ignored.
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockVoiceNote(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("voice_note") InputMediaVoiceNote voiceNote,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.voiceNote = voiceNote;
        this.caption = caption;
    }

    public static InputRichBlockVoiceNote of(InputMediaVoiceNote voiceNote) {
        return new InputRichBlockVoiceNote(InputRichBlockType.VOICE_NOTE, voiceNote, null);
    }

    /**
     * Type of the block, always 'voice_note'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * The voice note. Caption is ignored.
     */
    public InputMediaVoiceNote voiceNote() {
        return voiceNote;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public InputRichBlockVoiceNote withVoiceNote(InputMediaVoiceNote voiceNote) {
        return new InputRichBlockVoiceNote(type, voiceNote, caption);
    }

    public InputRichBlockVoiceNote withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockVoiceNote(type, voiceNote, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockVoiceNote)) {
            return false;
        }
        InputRichBlockVoiceNote that = (InputRichBlockVoiceNote) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.voiceNote, that.voiceNote)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.voiceNote, this.caption);
    }

    @Override
    public String toString() {
        return "InputRichBlockVoiceNote[type=" + this.type
                + ", voiceNote=" + this.voiceNote
                + ", caption=" + this.caption
                + "]";
    }
}
