package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Represents a community (a group of chats).
 *
 * @see <a href="https://core.telegram.org/bots/api#community">Community in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class Community {

    @JsonProperty("id")
    private final long id;

    @JsonProperty("name")
    private final String name;

    /**
     * Creates a new {@code Community} instance.
     *
     * @param id Unique identifier for this community. This number may have more than 32 significant
     *     bits and some programming languages may have difficulty/silent defects in interpreting
     *     it. But it has at most 52 significant bits, so a signed 64-bit integer or
     *     double-precision float type are safe for storing this identifier.
     * @param name Name of the community
     */
    @JsonCreator
    public Community(
            @JsonProperty("id") long id,
            @JsonProperty("name") String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Unique identifier for this community. This number may have more than 32 significant bits and
     * some programming languages may have difficulty/silent defects in interpreting it. But it has
     * at most 52 significant bits, so a signed 64-bit integer or double-precision float type are
     * safe for storing this identifier.
     */
    public long id() {
        return id;
    }

    /**
     * Name of the community
     */
    public String name() {
        return name;
    }

    public Community withId(long id) {
        return new Community(id, name);
    }

    public Community withName(String name) {
        return new Community(id, name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Community)) {
            return false;
        }
        Community that = (Community) o;
        return this.id == that.id
                && Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.name);
    }

    @Override
    public String toString() {
        return "Community[id=" + this.id
                + ", name=" + this.name
                + "]";
    }
}
