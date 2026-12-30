package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.User;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object describes the access settings of a bot.
 *
 * @see <a href="https://core.telegram.org/bots/api#botaccesssettings">BotAccessSettings in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class BotAccessSettings {

    @JsonProperty("is_access_restricted")
    private final boolean isAccessRestricted;

    @JsonProperty("added_users")
    private final @Nullable List<User> addedUsers;

    /**
     * Creates a new {@code BotAccessSettings} instance.
     *
     * @param isAccessRestricted True, if only selected users can access the bot. The bot's owner
     *     can always access it.
     * @param addedUsers The list of other users who have access to the bot if the access is
     *     restricted
     */
    @JsonCreator
    public BotAccessSettings(
            @JsonProperty("is_access_restricted") boolean isAccessRestricted,
            @JsonProperty("added_users") @Nullable List<User> addedUsers) {
        this.isAccessRestricted = isAccessRestricted;
        this.addedUsers = addedUsers;
    }

    public static BotAccessSettings of(boolean isAccessRestricted) {
        return new BotAccessSettings(isAccessRestricted, null);
    }

    /**
     * True, if only selected users can access the bot. The bot's owner can always access it.
     */
    public boolean isAccessRestricted() {
        return isAccessRestricted;
    }

    /**
     * The list of other users who have access to the bot if the access is restricted
     */
    public @Nullable List<User> addedUsers() {
        return addedUsers;
    }

    public BotAccessSettings withIsAccessRestricted(boolean isAccessRestricted) {
        return new BotAccessSettings(isAccessRestricted, addedUsers);
    }

    public BotAccessSettings withAddedUsers(@Nullable List<User> addedUsers) {
        return new BotAccessSettings(isAccessRestricted, addedUsers);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BotAccessSettings)) {
            return false;
        }
        BotAccessSettings that = (BotAccessSettings) o;
        return this.isAccessRestricted == that.isAccessRestricted
                && Objects.equals(this.addedUsers, that.addedUsers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.isAccessRestricted, this.addedUsers);
    }

    @Override
    public String toString() {
        return "BotAccessSettings[isAccessRestricted=" + this.isAccessRestricted
                + ", addedUsers=" + this.addedUsers
                + "]";
    }
}
