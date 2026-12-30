package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Message;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to stream a partial message to a user while the message is being generated. Note
 * that the streamed draft is ephemeral and acts as a temporary 30-second preview - once the output
 * is finalized, you must call sendMessage with the complete message to persist it in the user's
 * chat. Returns True on success.
 *
 * @param chatId Unique identifier for the target private chat
 * @param messageThreadId Unique identifier for the target message thread
 * @param draftId Unique identifier of the message draft; must be non-zero. Changes to drafts with
 *     the same identifier are animated. Otherwise, the draft is replaced without animation.
 * @param text Text of the message to be sent, 0-4096 characters after entities parsing. Pass an
 *     empty text to show a 'Thinking…' placeholder.
 * @param parseMode Mode for parsing entities in the message text. See formatting options for more
 *     details.
 * @param entities A JSON-serialized list of special entities that appear in message text, which can
 *     be specified instead of parse_mode
 * @param canStop Pass True to show the user a button to stop further drafts. The bot will receive
 *     an Update 'stopped_message_generation' if the user presses the button.
 * @param keepOnStop Pass True to keep the draft in the chat when the button is pressed. The draft
 *     will still disappear after a short time or if the bot sends a message. To fully preserve the
 *     partial draft, the bot should send it as a new message.
 * @see <a href="https://core.telegram.org/bots/api#sendmessagedraft">sendMessageDraft in the Bot API</a>
 */
public record SendMessageDraft(
    @JsonProperty("chat_id") long chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("draft_id") long draftId,
    @JsonProperty("text") @Nullable String text,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("entities") @Nullable List<MessageEntity> entities,
    @JsonProperty("can_stop") @Nullable Boolean canStop,
    @JsonProperty("keep_on_stop") @Nullable Boolean keepOnStop
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "sendMessageDraft";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static SendMessageDraft of(long chatId, long draftId) {
        return new SendMessageDraft(chatId, null, draftId, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendMessageDraft answer(Message message, long draftId) {
        return new SendMessageDraft(message.chat().id(), ReplyTarget.messageThreadId(message), draftId, null, null, null, null, null);
    }

    public SendMessageDraft withChatId(long chatId) {
        return new SendMessageDraft(chatId, messageThreadId, draftId, text, parseMode, entities, canStop, keepOnStop);
    }

    public SendMessageDraft withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendMessageDraft(chatId, messageThreadId, draftId, text, parseMode, entities, canStop, keepOnStop);
    }

    public SendMessageDraft withDraftId(long draftId) {
        return new SendMessageDraft(chatId, messageThreadId, draftId, text, parseMode, entities, canStop, keepOnStop);
    }

    public SendMessageDraft withText(@Nullable String text) {
        return new SendMessageDraft(chatId, messageThreadId, draftId, text, parseMode, entities, canStop, keepOnStop);
    }

    public SendMessageDraft withParseMode(@Nullable ParseMode parseMode) {
        return new SendMessageDraft(chatId, messageThreadId, draftId, text, parseMode, entities, canStop, keepOnStop);
    }

    public SendMessageDraft withEntities(@Nullable List<MessageEntity> entities) {
        return new SendMessageDraft(chatId, messageThreadId, draftId, text, parseMode, entities, canStop, keepOnStop);
    }

    public SendMessageDraft withCanStop(@Nullable Boolean canStop) {
        return new SendMessageDraft(chatId, messageThreadId, draftId, text, parseMode, entities, canStop, keepOnStop);
    }

    public SendMessageDraft withKeepOnStop(@Nullable Boolean keepOnStop) {
        return new SendMessageDraft(chatId, messageThreadId, draftId, text, parseMode, entities, canStop, keepOnStop);
    }
}
