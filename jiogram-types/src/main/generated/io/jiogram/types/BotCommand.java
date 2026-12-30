package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a bot command.
 *
 * @see <a href="https://core.telegram.org/bots/api#botcommand">BotCommand in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class BotCommand {

    @JsonProperty("command")
    private final String command;

    @JsonProperty("description")
    private final String description;

    @JsonProperty("is_ephemeral")
    private final @Nullable Boolean isEphemeral;

    /**
     * Creates a new {@code BotCommand} instance.
     *
     * @param command Text of the command; 1-32 characters. Can contain only lowercase English
     *     letters, digits and underscores.
     * @param description Description of the command; 1-256 characters
     * @param isEphemeral True, if the command sends an ephemeral message, which can be seen only by
     *     the sender of the message and the bot
     */
    @JsonCreator
    public BotCommand(
            @JsonProperty("command") String command,
            @JsonProperty("description") String description,
            @JsonProperty("is_ephemeral") @Nullable Boolean isEphemeral) {
        this.command = command;
        this.description = description;
        this.isEphemeral = isEphemeral;
    }

    public static BotCommand of(String command, String description) {
        return new BotCommand(command, description, null);
    }

    /**
     * Text of the command; 1-32 characters. Can contain only lowercase English letters, digits and
     * underscores.
     */
    public String command() {
        return command;
    }

    /**
     * Description of the command; 1-256 characters
     */
    public String description() {
        return description;
    }

    /**
     * True, if the command sends an ephemeral message, which can be seen only by the sender of the
     * message and the bot
     */
    public @Nullable Boolean isEphemeral() {
        return isEphemeral;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BotCommand)) {
            return false;
        }
        BotCommand that = (BotCommand) o;
        return Objects.equals(this.command, that.command)
                && Objects.equals(this.description, that.description)
                && Objects.equals(this.isEphemeral, that.isEphemeral);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.command, this.description, this.isEphemeral);
    }

    @Override
    public String toString() {
        return "BotCommand[command=" + this.command
                + ", description=" + this.description
                + ", isEphemeral=" + this.isEphemeral
                + "]";
    }
}
