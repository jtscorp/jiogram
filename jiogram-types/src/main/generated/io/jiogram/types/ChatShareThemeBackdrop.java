package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.UniqueGiftBackdropColors;
import java.util.Objects;

/**
 * This object describes a backdrop, which can be used as the background of a theme of the screen
 * for sharing a link to a user or a chat.
 *
 * @see <a href="https://core.telegram.org/bots/api#chatsharethemebackdrop">ChatShareThemeBackdrop in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class ChatShareThemeBackdrop {

    @JsonProperty("id")
    private final long id;

    @JsonProperty("name")
    private final String name;

    @JsonProperty("colors")
    private final UniqueGiftBackdropColors colors;

    /**
     * Creates a new {@code ChatShareThemeBackdrop} instance.
     *
     * @param id Unique identifier of the backdrop
     * @param name Name of the backdrop
     * @param colors Colors of the backdrop
     */
    @JsonCreator
    public ChatShareThemeBackdrop(
            @JsonProperty("id") long id,
            @JsonProperty("name") String name,
            @JsonProperty("colors") UniqueGiftBackdropColors colors) {
        this.id = id;
        this.name = name;
        this.colors = colors;
    }

    /**
     * Unique identifier of the backdrop
     */
    public long id() {
        return id;
    }

    /**
     * Name of the backdrop
     */
    public String name() {
        return name;
    }

    /**
     * Colors of the backdrop
     */
    public UniqueGiftBackdropColors colors() {
        return colors;
    }

    public ChatShareThemeBackdrop withId(long id) {
        return new ChatShareThemeBackdrop(id, name, colors);
    }

    public ChatShareThemeBackdrop withName(String name) {
        return new ChatShareThemeBackdrop(id, name, colors);
    }

    public ChatShareThemeBackdrop withColors(UniqueGiftBackdropColors colors) {
        return new ChatShareThemeBackdrop(id, name, colors);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ChatShareThemeBackdrop)) {
            return false;
        }
        ChatShareThemeBackdrop that = (ChatShareThemeBackdrop) o;
        return this.id == that.id
                && Objects.equals(this.name, that.name)
                && Objects.equals(this.colors, that.colors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name, this.colors);
    }

    @Override
    public String toString() {
        return "ChatShareThemeBackdrop[id=" + this.id
                + ", name=" + this.name
                + ", colors=" + this.colors
                + "]";
    }
}
