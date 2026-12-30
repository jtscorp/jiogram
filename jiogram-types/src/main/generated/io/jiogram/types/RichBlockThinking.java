package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;

/**
 * A block with a 'Thinking…' placeholder, corresponding to the custom HTML tag &lt;tg-thinking&gt;.
 * The block may be used only in sendRichMessageDraft, therefore it can't be received in messages.
 * See https://t.me/addemoji/AIActions for examples of custom emoji that are recommended for usage
 * in the block.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockthinking">RichBlockThinking in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockThinking implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    /**
     * Creates a new {@code RichBlockThinking} instance.
     *
     * @param type Type of the block, always 'thinking'
     * @param text Text of the block. See https://t.me/addemoji/AIActions for examples of custom
     *     emoji that are recommended for usage in the block.
     */
    @JsonCreator
    public RichBlockThinking(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("text") RichText text) {
        this.type = type;
        this.text = text;
    }

    public static RichBlockThinking of(RichText text) {
        return new RichBlockThinking(RichBlockType.THINKING, text);
    }

    /**
     * Type of the block, always 'thinking'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Text of the block. See https://t.me/addemoji/AIActions for examples of custom emoji that are
     * recommended for usage in the block.
     */
    public RichText text() {
        return text;
    }

    public RichBlockThinking withText(RichText text) {
        return new RichBlockThinking(type, text);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockThinking)) {
            return false;
        }
        RichBlockThinking that = (RichBlockThinking) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text);
    }

    @Override
    public String toString() {
        return "RichBlockThinking[type=" + this.type
                + ", text=" + this.text
                + "]";
    }
}
