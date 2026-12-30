package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.ChatMember;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to get a list of administrators in a chat. Returns an Array of ChatMember
 * objects.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup or
 *     channel in the format &#64;username
 * @param returnBots Pass True to additionally receive all bots that are administrators of the chat.
 *     By default, bots other than the current bot are omitted.
 * @see <a href="https://core.telegram.org/bots/api#getchatadministrators">getChatAdministrators in the Bot API</a>
 */
public record GetChatAdministrators(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("return_bots") @Nullable Boolean returnBots
) implements TelegramMethod<List<ChatMember>> {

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

    public GetChatAdministrators withChatId(ChatId chatId) {
        return new GetChatAdministrators(chatId, returnBots);
    }

    public GetChatAdministrators withReturnBots(@Nullable Boolean returnBots) {
        return new GetChatAdministrators(chatId, returnBots);
    }
}
