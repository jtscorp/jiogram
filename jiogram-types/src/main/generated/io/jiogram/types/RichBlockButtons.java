package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichMessageButton;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block containing a list of buttons that are shown in one row, corresponding to the custom HTML
 * tag &lt;tg-button-row&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockbuttons">RichBlockButtons in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockButtons implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("buttons")
    private final List<RichMessageButton> buttons;

    @JsonProperty("align")
    private final @Nullable String align;

    /**
     * Creates a new {@code RichBlockButtons} instance.
     *
     * @param type Type of the block, always 'buttons'
     * @param buttons The buttons
     * @param align Horizontal alignment of the buttons. Currently, must be one of 'left', 'center',
     *     or 'right'.
     */
    @JsonCreator
    public RichBlockButtons(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("buttons") List<RichMessageButton> buttons,
            @JsonProperty("align") @Nullable String align) {
        this.type = type;
        this.buttons = buttons;
        this.align = align;
    }

    public static RichBlockButtons of(List<RichMessageButton> buttons) {
        return new RichBlockButtons(RichBlockType.BUTTONS, buttons, null);
    }

    /**
     * Type of the block, always 'buttons'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * The buttons
     */
    public List<RichMessageButton> buttons() {
        return buttons;
    }

    /**
     * Horizontal alignment of the buttons. Currently, must be one of 'left', 'center', or 'right'.
     */
    public @Nullable String align() {
        return align;
    }

    public RichBlockButtons withButtons(List<RichMessageButton> buttons) {
        return new RichBlockButtons(type, buttons, align);
    }

    public RichBlockButtons withAlign(@Nullable String align) {
        return new RichBlockButtons(type, buttons, align);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockButtons)) {
            return false;
        }
        RichBlockButtons that = (RichBlockButtons) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.buttons, that.buttons)
                && Objects.equals(this.align, that.align);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.buttons, this.align);
    }

    @Override
    public String toString() {
        return "RichBlockButtons[type=" + this.type
                + ", buttons=" + this.buttons
                + ", align=" + this.align
                + "]";
    }
}
