package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichMessageButton;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A block containing a list of buttons that are shown in one row, corresponding to the custom HTML
 * tag &lt;tg-button-row&gt;.
 *
 * @param type Type of the block, always 'buttons'
 * @param buttons List of 1-8 buttons to send
 * @param align Horizontal alignment of the buttons. Currently, must be one of 'left', 'center', or
 *     'right'.
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockbuttons">InputRichBlockButtons in the Bot API</a>
 */
public record InputRichBlockButtons(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("buttons") List<RichMessageButton> buttons,
    @JsonProperty("align") @Nullable String align
) implements InputRichBlock {

    public static InputRichBlockButtons of(List<RichMessageButton> buttons) {
        return new InputRichBlockButtons(InputRichBlockType.BUTTONS, buttons, null);
    }

    public InputRichBlockButtons withButtons(List<RichMessageButton> buttons) {
        return new InputRichBlockButtons(type, buttons, align);
    }

    public InputRichBlockButtons withAlign(@Nullable String align) {
        return new InputRichBlockButtons(type, buttons, align);
    }
}
