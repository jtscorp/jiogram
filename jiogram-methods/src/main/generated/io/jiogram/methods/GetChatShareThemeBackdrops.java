package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatShareThemeBackdrops;
import io.jiogram.types.TelegramMethod;

/**
 * Use this method to get the list of backdrops, which can be used as the background of a theme of
 * the screen for sharing a link to a user or a chat. Requires no parameters. Returns a
 * ChatShareThemeBackdrops object.
 *
 * @see <a href="https://core.telegram.org/bots/api#getchatsharethemebackdrops">getChatShareThemeBackdrops in the Bot API</a>
 */
public record GetChatShareThemeBackdrops(

) implements TelegramMethod<ChatShareThemeBackdrops> {

    @Override
    public String apiMethod() {
        return "getChatShareThemeBackdrops";
    }

    @Override
    public String apiReturnType() {
        return "ChatShareThemeBackdrops";
    }
}
