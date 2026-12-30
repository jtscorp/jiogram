package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatShareThemeBackdrop;
import java.util.List;

/**
 * This object contains a list of backdrops, which can be used as the background of a theme of the
 * screen for sharing a link to a user or a chat.
 *
 * @param backdrops The list of backdrops
 * @see <a href="https://core.telegram.org/bots/api#chatsharethemebackdrops">ChatShareThemeBackdrops in the Bot API</a>
 */
public record ChatShareThemeBackdrops(
    @JsonProperty("backdrops") List<ChatShareThemeBackdrop> backdrops
) {

    public ChatShareThemeBackdrops withBackdrops(List<ChatShareThemeBackdrop> backdrops) {
        return new ChatShareThemeBackdrops(backdrops);
    }
}
