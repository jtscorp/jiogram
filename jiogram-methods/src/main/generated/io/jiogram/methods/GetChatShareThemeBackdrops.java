package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import io.jiogram.types.ChatShareThemeBackdrops;
import io.jiogram.types.TelegramMethod;

/**
 * Use this method to get the list of backdrops, which can be used as the background of a theme of
 * the screen for sharing a link to a user or a chat. Requires no parameters. Returns a
 * ChatShareThemeBackdrops object.
 *
 * @see <a href="https://core.telegram.org/bots/api#getchatsharethemebackdrops">getChatShareThemeBackdrops in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class GetChatShareThemeBackdrops implements TelegramMethod<ChatShareThemeBackdrops> {

    /**
     * Creates a new {@code GetChatShareThemeBackdrops} instance.
     */
    public GetChatShareThemeBackdrops() {
    }

    @Override
    public String apiMethod() {
        return "getChatShareThemeBackdrops";
    }

    @Override
    public String apiReturnType() {
        return "ChatShareThemeBackdrops";
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GetChatShareThemeBackdrops;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public String toString() {
        return "GetChatShareThemeBackdrops[]";
    }
}
