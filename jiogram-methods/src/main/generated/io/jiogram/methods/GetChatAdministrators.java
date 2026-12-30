package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.ChatMember;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to get a list of administrators in a chat. Returns an Array of ChatMember
 * objects.
 *
 * @see <a href="https://core.telegram.org/bots/api#getchatadministrators">getChatAdministrators in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class GetChatAdministrators implements TelegramMethod<List<ChatMember>> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("return_bots")
    private final @Nullable Boolean returnBots;

    /**
     * Creates a new {@code GetChatAdministrators} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup or
     *     channel in the format &#64;username
     * @param returnBots Pass True to additionally receive all bots that are administrators of the
     *     chat. By default, bots other than the current bot are omitted.
     */
    @JsonCreator
    public GetChatAdministrators(
            @JsonProperty("chat_id") ChatId chatId,
            @JsonProperty("return_bots") @Nullable Boolean returnBots) {
        this.chatId = chatId;
        this.returnBots = returnBots;
    }

    @Override
    public String apiMethod() {
        return "getChatAdministrators";
    }

    @Override
    public String apiReturnType() {
        return "Array of ChatMember";
    }

    public static GetChatAdministrators of(ChatId chatId) {
        return new GetChatAdministrators(chatId, null);
    }

    /**
     * Unique identifier for the target chat or username of the target supergroup or channel in the
     * format &#64;username
     */
    public ChatId chatId() {
        return chatId;
    }

    /**
     * Pass True to additionally receive all bots that are administrators of the chat. By default,
     * bots other than the current bot are omitted.
     */
    public @Nullable Boolean returnBots() {
        return returnBots;
    }

    public GetChatAdministrators withChatId(ChatId chatId) {
        return new GetChatAdministrators(chatId, returnBots);
    }

    public GetChatAdministrators withReturnBots(@Nullable Boolean returnBots) {
        return new GetChatAdministrators(chatId, returnBots);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetChatAdministrators)) {
            return false;
        }
        GetChatAdministrators that = (GetChatAdministrators) o;
        return Objects.equals(this.chatId, that.chatId)
                && Objects.equals(this.returnBots, that.returnBots);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.returnBots);
    }

    @Override
    public String toString() {
        return "GetChatAdministrators[chatId=" + this.chatId
                + ", returnBots=" + this.returnBots
                + "]";
    }
}
