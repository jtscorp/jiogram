package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatShareThemeBackdrop;
import java.util.List;
import java.util.Objects;

/**
 * This object contains a list of backdrops, which can be used as the background of a theme of the
 * screen for sharing a link to a user or a chat.
 *
 * @see <a href="https://core.telegram.org/bots/api#chatsharethemebackdrops">ChatShareThemeBackdrops in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class ChatShareThemeBackdrops {

    @JsonProperty("backdrops")
    private final List<ChatShareThemeBackdrop> backdrops;

    /**
     * Creates a new {@code ChatShareThemeBackdrops} instance.
     *
     * @param backdrops The list of backdrops
     */
    @JsonCreator
    public ChatShareThemeBackdrops(
            @JsonProperty("backdrops") List<ChatShareThemeBackdrop> backdrops) {
        this.backdrops = backdrops;
    }

    /**
     * The list of backdrops
     */
    public List<ChatShareThemeBackdrop> backdrops() {
        return backdrops;
    }

    public ChatShareThemeBackdrops withBackdrops(List<ChatShareThemeBackdrop> backdrops) {
        return new ChatShareThemeBackdrops(backdrops);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ChatShareThemeBackdrops)) {
            return false;
        }
        ChatShareThemeBackdrops that = (ChatShareThemeBackdrops) o;
        return Objects.equals(this.backdrops, that.backdrops);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.backdrops);
    }

    @Override
    public String toString() {
        return "ChatShareThemeBackdrops[backdrops=" + this.backdrops
                + "]";
    }
}
