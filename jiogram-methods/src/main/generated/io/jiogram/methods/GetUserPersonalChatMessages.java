package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Message;
import io.jiogram.types.TelegramMethod;
import java.util.List;

/**
 * Use this method to get the last messages from the personal chat (i.e., the chat currently added
 * to their profile) of a given user. On success, an Array of Message objects is returned.
 *
 * @param userId Unique identifier for the target user
 * @param limit The maximum number of messages to return; 1-20
 * @see <a href="https://core.telegram.org/bots/api#getuserpersonalchatmessages">getUserPersonalChatMessages in the Bot API</a>
 */
public record GetUserPersonalChatMessages(
    @JsonProperty("user_id") long userId,
    @JsonProperty("limit") long limit
) implements TelegramMethod<List<Message>> {

    @Override
    public String apiMethod() {
        return "getUserPersonalChatMessages";
    }

    @Override
    public String apiReturnType() {
        return "Array of Message";
    }

    public GetUserPersonalChatMessages withUserId(long userId) {
        return new GetUserPersonalChatMessages(userId, limit);
    }

    public GetUserPersonalChatMessages withLimit(long limit) {
        return new GetUserPersonalChatMessages(userId, limit);
    }
}
