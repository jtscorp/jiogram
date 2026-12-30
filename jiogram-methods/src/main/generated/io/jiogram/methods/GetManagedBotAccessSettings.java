package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.BotAccessSettings;
import io.jiogram.types.TelegramMethod;

/**
 * Use this method to get the access settings of a managed bot. Returns a BotAccessSettings object
 * on success.
 *
 * @param userId User identifier of the managed bot whose access settings will be returned
 * @see <a href="https://core.telegram.org/bots/api#getmanagedbotaccesssettings">getManagedBotAccessSettings in the Bot API</a>
 */
public record GetManagedBotAccessSettings(
    @JsonProperty("user_id") long userId
) implements TelegramMethod<BotAccessSettings> {

    @Override
    public String apiMethod() {
        return "getManagedBotAccessSettings";
    }

    @Override
    public String apiReturnType() {
        return "BotAccessSettings";
    }

    public GetManagedBotAccessSettings withUserId(long userId) {
        return new GetManagedBotAccessSettings(userId);
    }
}
