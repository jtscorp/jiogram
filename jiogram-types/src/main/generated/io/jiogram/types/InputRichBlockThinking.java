package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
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
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockthinking">InputRichBlockThinking in the Bot API</a>
 */
public record InputRichBlockThinking(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("text") RichText text
) implements InputRichBlock {

    public static InputRichBlockThinking of(RichText text) {
        return new InputRichBlockThinking(InputRichBlockType.THINKING, text);
    }

    public InputRichBlockThinking withText(RichText text) {
        return new InputRichBlockThinking(type, text);
    }
}
