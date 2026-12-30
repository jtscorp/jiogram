package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatShareThemeType;
import io.jiogram.types.UniqueGift;

/**
 * The theme based on a unique gift owned by the user or the chat.
 *
 * @param type Type of the theme, always 'unique_gift'
 * @param gift The gift
 * @see <a href="https://core.telegram.org/bots/api#chatsharethemeuniquegift">ChatShareThemeUniqueGift in the Bot API</a>
 */
public record ChatShareThemeUniqueGift(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) ChatShareThemeType type,
    @JsonProperty("gift") UniqueGift gift
) implements ChatShareTheme {

    public static ChatShareThemeUniqueGift of(UniqueGift gift) {
        return new ChatShareThemeUniqueGift(ChatShareThemeType.UNIQUE_GIFT, gift);
    }

    public ChatShareThemeUniqueGift withGift(UniqueGift gift) {
        return new ChatShareThemeUniqueGift(type, gift);
    }
}
