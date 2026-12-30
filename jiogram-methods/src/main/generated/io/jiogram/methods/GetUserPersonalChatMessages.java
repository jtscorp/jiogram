package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Message;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import java.util.Objects;

/**
 * Use this method to get the last messages from the personal chat (i.e., the chat currently added
 * to their profile) of a given user. On success, an Array of Message objects is returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#getuserpersonalchatmessages">getUserPersonalChatMessages in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class GetUserPersonalChatMessages implements TelegramMethod<List<Message>> {

    @JsonProperty("user_id")
    private final long userId;

    @JsonProperty("limit")
    private final long limit;

    /**
     * Creates a new {@code GetUserPersonalChatMessages} instance.
     *
     * @param userId Unique identifier for the target user
     * @param limit The maximum number of messages to return; 1-20
     */
    @JsonCreator
    public GetUserPersonalChatMessages(
            @JsonProperty("user_id") long userId,
            @JsonProperty("limit") long limit) {
        this.userId = userId;
        this.limit = limit;
    }

    @Override
    public String apiMethod() {
        return "getUserPersonalChatMessages";
    }

    @Override
    public String apiReturnType() {
        return "Array of Message";
    }

    /**
     * Unique identifier for the target user
     */
    public long userId() {
        return userId;
    }

    /**
     * The maximum number of messages to return; 1-20
     */
    public long limit() {
        return limit;
    }

    public GetUserPersonalChatMessages withUserId(long userId) {
        return new GetUserPersonalChatMessages(userId, limit);
    }

    public GetUserPersonalChatMessages withLimit(long limit) {
        return new GetUserPersonalChatMessages(userId, limit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetUserPersonalChatMessages)) {
            return false;
        }
        GetUserPersonalChatMessages that = (GetUserPersonalChatMessages) o;
        return this.userId == that.userId
                && this.limit == that.limit;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.userId, this.limit);
    }

    @Override
    public String toString() {
        return "GetUserPersonalChatMessages[userId=" + this.userId
                + ", limit=" + this.limit
                + "]";
    }
}
