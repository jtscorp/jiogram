package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * A bot command.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextbotcommand">RichTextBotCommand in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextBotCommand implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("bot_command")
    private final String botCommand;

    /**
     * Creates a new {@code RichTextBotCommand} instance.
     *
     * @param type Type of the rich text, always 'bot_command'
     * @param text The text
     * @param botCommand The bot command
     */
    @JsonCreator
    public RichTextBotCommand(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("bot_command") String botCommand) {
        this.type = type;
        this.text = text;
        this.botCommand = botCommand;
    }

    public static RichTextBotCommand of(RichText text, String botCommand) {
        return new RichTextBotCommand(RichTextType.BOT_COMMAND, text, botCommand);
    }

    /**
     * Type of the rich text, always 'bot_command'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The text
     */
    public RichText text() {
        return text;
    }

    /**
     * The bot command
     */
    public String botCommand() {
        return botCommand;
    }

    public RichTextBotCommand withText(RichText text) {
        return new RichTextBotCommand(type, text, botCommand);
    }

    public RichTextBotCommand withBotCommand(String botCommand) {
        return new RichTextBotCommand(type, text, botCommand);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextBotCommand)) {
            return false;
        }
        RichTextBotCommand that = (RichTextBotCommand) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.botCommand, that.botCommand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.botCommand);
    }

    @Override
    public String toString() {
        return "RichTextBotCommand[type=" + this.type
                + ", text=" + this.text
                + ", botCommand=" + this.botCommand
                + "]";
    }
}
