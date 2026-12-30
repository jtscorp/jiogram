package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatShareThemeType;
import io.jiogram.types.EmojiType;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * The theme with emoji placed on a background.
 *
 * @see <a href="https://core.telegram.org/bots/api#chatsharethemeemoji">ChatShareThemeEmoji in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class ChatShareThemeEmoji implements ChatShareTheme {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final ChatShareThemeType type;

    @JsonProperty("emojis")
    private final List<EmojiType> emojis;

    @JsonProperty("background_backdrop_id")
    private final @Nullable Long backgroundBackdropId;

    /**
     * Creates a new {@code ChatShareThemeEmoji} instance.
     *
     * @param type Type of the theme, always 'emoji'
     * @param emojis The emoji; 0-6 regular or custom emoji
     * @param backgroundBackdropId Identifier of the backdrop used as the background; omitted if the
     *     default background is used. Use getChatShareThemeBackdrops to get details about the
     *     backdrop.
     */
    @JsonCreator
    public ChatShareThemeEmoji(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) ChatShareThemeType type,
            @JsonProperty("emojis") List<EmojiType> emojis,
            @JsonProperty("background_backdrop_id") @Nullable Long backgroundBackdropId) {
        this.type = type;
        this.emojis = emojis;
        this.backgroundBackdropId = backgroundBackdropId;
    }

    public static ChatShareThemeEmoji of(List<EmojiType> emojis) {
        return new ChatShareThemeEmoji(ChatShareThemeType.EMOJI, emojis, null);
    }

    /**
     * Type of the theme, always 'emoji'
     */
    public ChatShareThemeType type() {
        return type;
    }

    /**
     * The emoji; 0-6 regular or custom emoji
     */
    public List<EmojiType> emojis() {
        return emojis;
    }

    /**
     * Identifier of the backdrop used as the background; omitted if the default background is used.
     * Use getChatShareThemeBackdrops to get details about the backdrop.
     */
    public @Nullable Long backgroundBackdropId() {
        return backgroundBackdropId;
    }

    public ChatShareThemeEmoji withEmojis(List<EmojiType> emojis) {
        return new ChatShareThemeEmoji(type, emojis, backgroundBackdropId);
    }

    public ChatShareThemeEmoji withBackgroundBackdropId(@Nullable Long backgroundBackdropId) {
        return new ChatShareThemeEmoji(type, emojis, backgroundBackdropId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ChatShareThemeEmoji)) {
            return false;
        }
        ChatShareThemeEmoji that = (ChatShareThemeEmoji) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.emojis, that.emojis)
                && Objects.equals(this.backgroundBackdropId, that.backgroundBackdropId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.emojis, this.backgroundBackdropId);
    }

    @Override
    public String toString() {
        return "ChatShareThemeEmoji[type=" + this.type
                + ", emojis=" + this.emojis
                + ", backgroundBackdropId=" + this.backgroundBackdropId
                + "]";
    }
}
