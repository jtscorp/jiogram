package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a bot command.
 *
 * @param command Text of the command; 1-32 characters. Can contain only lowercase English letters,
 *     digits and underscores.
 * @param description Description of the command; 1-256 characters
 * @param isEphemeral True, if the command sends an ephemeral message, which can be seen only by the
 *     sender of the message and the bot
 * @see <a href="https://core.telegram.org/bots/api#botcommand">BotCommand in the Bot API</a>
 */
public record BotCommand(
    @JsonProperty("command") String command,
    @JsonProperty("description") String description,
    @JsonProperty("is_ephemeral") @Nullable Boolean isEphemeral
) {

    public static BotCommand of(String command, String description) {
        return new BotCommand(command, description, null);
    }

    public BotCommand withCommand(String command) {
        return new BotCommand(command, description, isEphemeral);
    }

    public BotCommand withDescription(String description) {
        return new BotCommand(command, description, isEphemeral);
    }

    public BotCommand withIsEphemeral(@Nullable Boolean isEphemeral) {
        return new BotCommand(command, description, isEphemeral);
    }
}
