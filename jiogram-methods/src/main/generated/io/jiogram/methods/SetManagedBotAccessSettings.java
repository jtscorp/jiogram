package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to change the access settings of a managed bot. Returns True on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#setmanagedbotaccesssettings">setManagedBotAccessSettings in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SetManagedBotAccessSettings implements TelegramMethod<Boolean> {

    @JsonProperty("user_id")
    private final long userId;

    @JsonProperty("is_access_restricted")
    private final boolean isAccessRestricted;

    @JsonProperty("added_user_ids")
    private final @Nullable List<Long> addedUserIds;

    /**
     * Creates a new {@code SetManagedBotAccessSettings} instance.
     *
     * @param userId User identifier of the managed bot whose access settings will be changed
     * @param isAccessRestricted Pass True if only selected users can access the bot. The bot's
     *     owner can always access it.
     * @param addedUserIds A JSON-serialized list of up to 10 identifiers of users who will have
     *     access to the bot in addition to its owner. Ignored if is_access_restricted is False.
     */
    @JsonCreator
    public SetManagedBotAccessSettings(
            @JsonProperty("user_id") long userId,
            @JsonProperty("is_access_restricted") boolean isAccessRestricted,
            @JsonProperty("added_user_ids") @Nullable List<Long> addedUserIds) {
        this.userId = userId;
        this.isAccessRestricted = isAccessRestricted;
        this.addedUserIds = addedUserIds;
    }

    @Override
    public String apiMethod() {
        return "setManagedBotAccessSettings";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static SetManagedBotAccessSettings of(long userId, boolean isAccessRestricted) {
        return new SetManagedBotAccessSettings(userId, isAccessRestricted, null);
    }

    /**
     * User identifier of the managed bot whose access settings will be changed
     */
    public long userId() {
        return userId;
    }

    /**
     * Pass True if only selected users can access the bot. The bot's owner can always access it.
     */
    public boolean isAccessRestricted() {
        return isAccessRestricted;
    }

    /**
     * A JSON-serialized list of up to 10 identifiers of users who will have access to the bot in
     * addition to its owner. Ignored if is_access_restricted is False.
     */
    public @Nullable List<Long> addedUserIds() {
        return addedUserIds;
    }

    public SetManagedBotAccessSettings withUserId(long userId) {
        return new SetManagedBotAccessSettings(userId, isAccessRestricted, addedUserIds);
    }

    public SetManagedBotAccessSettings withIsAccessRestricted(boolean isAccessRestricted) {
        return new SetManagedBotAccessSettings(userId, isAccessRestricted, addedUserIds);
    }

    public SetManagedBotAccessSettings withAddedUserIds(@Nullable List<Long> addedUserIds) {
        return new SetManagedBotAccessSettings(userId, isAccessRestricted, addedUserIds);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SetManagedBotAccessSettings)) {
            return false;
        }
        SetManagedBotAccessSettings that = (SetManagedBotAccessSettings) o;
        return this.userId == that.userId
                && this.isAccessRestricted == that.isAccessRestricted
                && Objects.equals(this.addedUserIds, that.addedUserIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.userId, this.isAccessRestricted, this.addedUserIds);
    }

    @Override
    public String toString() {
        return "SetManagedBotAccessSettings[userId=" + this.userId
                + ", isAccessRestricted=" + this.isAccessRestricted
                + ", addedUserIds=" + this.addedUserIds
                + "]";
    }
}
