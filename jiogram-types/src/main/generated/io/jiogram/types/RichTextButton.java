package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichMessageButton;
import io.jiogram.types.RichTextType;

/**
 * A button.
 *
 * @param type Type of the rich text, always 'button'
 * @param button The button
 * @see <a href="https://core.telegram.org/bots/api#richtextbutton">RichTextButton in the Bot API</a>
 */
@JsonDeserialize
public record RichTextButton(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("button") RichMessageButton button
) implements RichText {

    public static RichTextButton of(RichMessageButton button) {
        return new RichTextButton(RichTextType.BUTTON, button);
    }

    public RichTextButton withButton(RichMessageButton button) {
        return new RichTextButton(type, button);
    }
}
