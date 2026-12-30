package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.Voice;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a voice note, corresponding to the HTML tag &lt;audio&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockvoicenote">RichBlockVoiceNote in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockVoiceNote implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("voice_note")
    private final Voice voiceNote;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockVoiceNote} instance.
     *
     * @param type Type of the block, always 'voice_note'
     * @param voiceNote The voice note
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockVoiceNote(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("voice_note") Voice voiceNote,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.voiceNote = voiceNote;
        this.caption = caption;
    }

    public static RichBlockVoiceNote of(Voice voiceNote) {
        return new RichBlockVoiceNote(RichBlockType.VOICE_NOTE, voiceNote, null);
    }

    /**
     * Type of the block, always 'voice_note'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * The voice note
     */
    public Voice voiceNote() {
        return voiceNote;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public RichBlockVoiceNote withVoiceNote(Voice voiceNote) {
        return new RichBlockVoiceNote(type, voiceNote, caption);
    }

    public RichBlockVoiceNote withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockVoiceNote(type, voiceNote, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockVoiceNote)) {
            return false;
        }
        RichBlockVoiceNote that = (RichBlockVoiceNote) o;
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
        return "RichBlockVoiceNote[type=" + this.type
                + ", voiceNote=" + this.voiceNote
                + ", caption=" + this.caption
                + "]";
    }
}
