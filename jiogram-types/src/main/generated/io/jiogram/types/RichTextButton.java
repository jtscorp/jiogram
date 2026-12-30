package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichMessageButton;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * A button.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextbutton">RichTextButton in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextButton implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("button")
    private final RichMessageButton button;

    /**
     * Creates a new {@code RichTextButton} instance.
     *
     * @param type Type of the rich text, always 'button'
     * @param button The button
     */
    @JsonCreator
    public RichTextButton(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("button") RichMessageButton button) {
        this.type = type;
        this.button = button;
    }

    public static RichTextButton of(RichMessageButton button) {
        return new RichTextButton(RichTextType.BUTTON, button);
    }

    /**
     * Type of the rich text, always 'button'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The button
     */
    public RichMessageButton button() {
        return button;
    }

    public RichTextButton withButton(RichMessageButton button) {
        return new RichTextButton(type, button);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextButton)) {
            return false;
        }
        RichTextButton that = (RichTextButton) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.button, that.button);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.button);
    }

    @Override
    public String toString() {
        return "RichTextButton[type=" + this.type
                + ", button=" + this.button
                + "]";
    }
}
