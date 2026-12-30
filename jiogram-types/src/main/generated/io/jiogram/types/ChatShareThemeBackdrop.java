package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.UniqueGiftBackdropColors;

/**
 * This object describes a backdrop, which can be used as the background of a theme of the screen
 * for sharing a link to a user or a chat.
 *
 * @param id Unique identifier of the backdrop
 * @param name Name of the backdrop
 * @param colors Colors of the backdrop
 * @see <a href="https://core.telegram.org/bots/api#chatsharethemebackdrop">ChatShareThemeBackdrop in the Bot API</a>
 */
public record ChatShareThemeBackdrop(
    @JsonProperty("id") long id,
    @JsonProperty("name") String name,
    @JsonProperty("colors") UniqueGiftBackdropColors colors
) {

    public ChatShareThemeBackdrop withId(long id) {
        return new ChatShareThemeBackdrop(id, name, colors);
    }

    public ChatShareThemeBackdrop withName(String name) {
        return new ChatShareThemeBackdrop(id, name, colors);
    }

    public ChatShareThemeBackdrop withColors(UniqueGiftBackdropColors colors) {
        return new ChatShareThemeBackdrop(id, name, colors);
    }
}
