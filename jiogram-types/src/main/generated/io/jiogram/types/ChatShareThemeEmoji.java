package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatShareThemeType;
import io.jiogram.types.EmojiType;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The theme with emoji placed on a background.
 *
 * @param type Type of the theme, always 'emoji'
 * @param emojis The emoji; 0-6 regular or custom emoji
 * @param backgroundBackdropId Identifier of the backdrop used as the background; omitted if the
 *     default background is used. Use getChatShareThemeBackdrops to get details about the backdrop.
 * @see <a href="https://core.telegram.org/bots/api#chatsharethemeemoji">ChatShareThemeEmoji in the Bot API</a>
 */
public record ChatShareThemeEmoji(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) ChatShareThemeType type,
    @JsonProperty("emojis") List<EmojiType> emojis,
    @JsonProperty("background_backdrop_id") @Nullable Long backgroundBackdropId
) implements ChatShareTheme {

    public static ChatShareThemeEmoji of(List<EmojiType> emojis) {
        return new ChatShareThemeEmoji(ChatShareThemeType.EMOJI, emojis, null);
    }

    public ChatShareThemeEmoji withEmojis(List<EmojiType> emojis) {
        return new ChatShareThemeEmoji(type, emojis, backgroundBackdropId);
    }

    public ChatShareThemeEmoji withBackgroundBackdropId(@Nullable Long backgroundBackdropId) {
        return new ChatShareThemeEmoji(type, emojis, backgroundBackdropId);
    }
}
