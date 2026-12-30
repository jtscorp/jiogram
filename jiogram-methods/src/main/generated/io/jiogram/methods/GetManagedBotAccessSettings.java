package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.BotAccessSettings;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;

/**
 * Use this method to get the access settings of a managed bot. Returns a BotAccessSettings object
 * on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#getmanagedbotaccesssettings">getManagedBotAccessSettings in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class GetManagedBotAccessSettings implements TelegramMethod<BotAccessSettings> {

    @JsonProperty("user_id")
    private final long userId;

    /**
     * Creates a new {@code GetManagedBotAccessSettings} instance.
     *
     * @param userId User identifier of the managed bot whose access settings will be returned
     */
    @JsonCreator
    public GetManagedBotAccessSettings(
            @JsonProperty("user_id") long userId) {
        this.userId = userId;
    }

    @Override
    public String apiMethod() {
        return "getManagedBotAccessSettings";
    }

    @Override
    public String apiReturnType() {
        return "BotAccessSettings";
    }

    /**
     * User identifier of the managed bot whose access settings will be returned
     */
    public long userId() {
        return userId;
    }

    public GetManagedBotAccessSettings withUserId(long userId) {
        return new GetManagedBotAccessSettings(userId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetManagedBotAccessSettings)) {
            return false;
        }
        GetManagedBotAccessSettings that = (GetManagedBotAccessSettings) o;
        return this.userId == that.userId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.userId);
    }

    @Override
    public String toString() {
        return "GetManagedBotAccessSettings[userId=" + this.userId
                + "]";
    }
}
