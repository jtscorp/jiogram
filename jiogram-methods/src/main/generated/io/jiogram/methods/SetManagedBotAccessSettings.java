package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to change the access settings of a managed bot. Returns True on success.
 *
 * @param userId User identifier of the managed bot whose access settings will be changed
 * @param isAccessRestricted Pass True if only selected users can access the bot. The bot's owner
 *     can always access it.
 * @param addedUserIds A JSON-serialized list of up to 10 identifiers of users who will have access
 *     to the bot in addition to its owner. Ignored if is_access_restricted is False.
 * @see <a href="https://core.telegram.org/bots/api#setmanagedbotaccesssettings">setManagedBotAccessSettings in the Bot API</a>
 */
public record SetManagedBotAccessSettings(
    @JsonProperty("user_id") long userId,
    @JsonProperty("is_access_restricted") boolean isAccessRestricted,
    @JsonProperty("added_user_ids") @Nullable List<Long> addedUserIds
) implements TelegramMethod<Boolean> {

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

    public SetManagedBotAccessSettings withUserId(long userId) {
        return new SetManagedBotAccessSettings(userId, isAccessRestricted, addedUserIds);
    }

    public SetManagedBotAccessSettings withIsAccessRestricted(boolean isAccessRestricted) {
        return new SetManagedBotAccessSettings(userId, isAccessRestricted, addedUserIds);
    }

    public SetManagedBotAccessSettings withAddedUserIds(@Nullable List<Long> addedUserIds) {
        return new SetManagedBotAccessSettings(userId, isAccessRestricted, addedUserIds);
    }
}
