package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatShareThemeType;
import io.jiogram.types.UniqueGift;
import java.util.Objects;

/**
 * The theme based on a unique gift owned by the user or the chat.
 *
 * @see <a href="https://core.telegram.org/bots/api#chatsharethemeuniquegift">ChatShareThemeUniqueGift in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class ChatShareThemeUniqueGift implements ChatShareTheme {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final ChatShareThemeType type;

    @JsonProperty("gift")
    private final UniqueGift gift;

    /**
     * Creates a new {@code ChatShareThemeUniqueGift} instance.
     *
     * @param type Type of the theme, always 'unique_gift'
     * @param gift The gift
     */
    @JsonCreator
    public ChatShareThemeUniqueGift(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) ChatShareThemeType type,
            @JsonProperty("gift") UniqueGift gift) {
        this.type = type;
        this.gift = gift;
    }

    public static ChatShareThemeUniqueGift of(UniqueGift gift) {
        return new ChatShareThemeUniqueGift(ChatShareThemeType.UNIQUE_GIFT, gift);
    }

    /**
     * Type of the theme, always 'unique_gift'
     */
    public ChatShareThemeType type() {
        return type;
    }

    /**
     * The gift
     */
    public UniqueGift gift() {
        return gift;
    }

    public ChatShareThemeUniqueGift withGift(UniqueGift gift) {
        return new ChatShareThemeUniqueGift(type, gift);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ChatShareThemeUniqueGift)) {
            return false;
        }
        ChatShareThemeUniqueGift that = (ChatShareThemeUniqueGift) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.gift, that.gift);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.gift);
    }

    @Override
    public String toString() {
        return "ChatShareThemeUniqueGift[type=" + this.type
                + ", gift=" + this.gift
                + "]";
    }
}
