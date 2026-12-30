package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A bot command.
 *
 * @param type Type of the rich text, always 'bot_command'
 * @param text The text
 * @param botCommand The bot command
 * @see <a href="https://core.telegram.org/bots/api#richtextbotcommand">RichTextBotCommand in the Bot API</a>
 */
@JsonDeserialize
public record RichTextBotCommand(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("bot_command") String botCommand
) implements RichText {

    public static RichTextBotCommand of(RichText text, String botCommand) {
        return new RichTextBotCommand(RichTextType.BOT_COMMAND, text, botCommand);
    }

    public RichTextBotCommand withText(RichText text) {
        return new RichTextBotCommand(type, text, botCommand);
    }

    public RichTextBotCommand withBotCommand(String botCommand) {
        return new RichTextBotCommand(type, text, botCommand);
    }
}
