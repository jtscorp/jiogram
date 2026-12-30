package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.User;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object describes the access settings of a bot.
 *
 * @param isAccessRestricted True, if only selected users can access the bot. The bot's owner can
 *     always access it.
 * @param addedUsers The list of other users who have access to the bot if the access is restricted
 * @see <a href="https://core.telegram.org/bots/api#botaccesssettings">BotAccessSettings in the Bot API</a>
 */
public record BotAccessSettings(
    @JsonProperty("is_access_restricted") boolean isAccessRestricted,
    @JsonProperty("added_users") @Nullable List<User> addedUsers
) {

    public static BotAccessSettings of(boolean isAccessRestricted) {
        return new BotAccessSettings(isAccessRestricted, null);
    }

    public BotAccessSettings withIsAccessRestricted(boolean isAccessRestricted) {
        return new BotAccessSettings(isAccessRestricted, addedUsers);
    }

    public BotAccessSettings withAddedUsers(@Nullable List<User> addedUsers) {
        return new BotAccessSettings(isAccessRestricted, addedUsers);
    }
}
