package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;

/**
 * A block with a 'Thinking…' placeholder, corresponding to the custom HTML tag &lt;tg-thinking&gt;.
 * The block may be used only in sendRichMessageDraft, therefore it can't be received in messages.
 * See https://t.me/addemoji/AIActions for examples of custom emoji that are recommended for usage
 * in the block.
 *
 * @param type Type of the block, always 'thinking'
 * @param text Text of the block. See https://t.me/addemoji/AIActions for examples of custom emoji
 *     that are recommended for usage in the block.
 * @see <a href="https://core.telegram.org/bots/api#richblockthinking">RichBlockThinking in the Bot API</a>
 */
public record RichBlockThinking(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("text") RichText text
) implements RichBlock {

    public static RichBlockThinking of(RichText text) {
        return new RichBlockThinking(RichBlockType.THINKING, text);
    }

    public RichBlockThinking withText(RichText text) {
        return new RichBlockThinking(type, text);
    }
}
