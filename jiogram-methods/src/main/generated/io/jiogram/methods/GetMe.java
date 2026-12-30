package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.BotFullInfo;
import io.jiogram.types.TelegramMethod;

/**
 * A simple method for testing your bot's authentication token. Requires no parameters. Returns
 * information about the bot in form of a BotFullInfo object.
 *
 * @see <a href="https://core.telegram.org/bots/api#getme">getMe in the Bot API</a>
 */
public record GetMe(

) implements TelegramMethod<BotFullInfo> {

    @Override
    public String apiMethod() {
        return "getMe";
    }

    @Override
    public String apiReturnType() {
        return "BotFullInfo";
    }
}
