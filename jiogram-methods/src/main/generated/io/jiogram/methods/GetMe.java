package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import io.jiogram.types.BotFullInfo;
import io.jiogram.types.TelegramMethod;

/**
 * A simple method for testing your bot's authentication token. Requires no parameters. Returns
 * information about the bot in form of a BotFullInfo object.
 *
 * @see <a href="https://core.telegram.org/bots/api#getme">getMe in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class GetMe implements TelegramMethod<BotFullInfo> {

    /**
     * Creates a new {@code GetMe} instance.
     */
    public GetMe() {
    }

    @Override
    public String apiMethod() {
        return "getMe";
    }

    @Override
    public String apiReturnType() {
        return "BotFullInfo";
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GetMe;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public String toString() {
        return "GetMe[]";
    }
}
