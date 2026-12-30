package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichMessageButton;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * A block containing a list of buttons that are shown in one row, corresponding to the custom HTML
 * tag &lt;tg-button-row&gt;.
 *
 * @param type Type of the block, always 'buttons'
 * @param buttons The buttons
 * @param align Horizontal alignment of the buttons. Currently, must be one of 'left', 'center', or
 *     'right'.
 * @see <a href="https://core.telegram.org/bots/api#richblockbuttons">RichBlockButtons in the Bot API</a>
 */
public record RichBlockButtons(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("buttons") List<RichMessageButton> buttons,
    @JsonProperty("align") @Nullable String align
) implements RichBlock {

    public static RichBlockButtons of(List<RichMessageButton> buttons) {
        return new RichBlockButtons(RichBlockType.BUTTONS, buttons, null);
    }

    public RichBlockButtons withButtons(List<RichMessageButton> buttons) {
        return new RichBlockButtons(type, buttons, align);
    }

    public RichBlockButtons withAlign(@Nullable String align) {
        return new RichBlockButtons(type, buttons, align);
    }
}
