package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichMessage;
import io.jiogram.types.Message;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to stream a partial rich message to a user while the message is being generated.
 * Note that the streamed draft is ephemeral and acts as a temporary 30-second preview - once the
 * output is finalized, you must call sendRichMessage with the complete message to persist it in the
 * user's chat. Returns True on success.
 *
 * @param chatId Unique identifier for the target private chat
 * @param messageThreadId Unique identifier for the target message thread
 * @param draftId Unique identifier of the message draft; must be non-zero. Changes to drafts with
 *     the same identifier are animated. Otherwise, the draft is replaced without animation.
 * @param richMessage The partial message to be streamed. Direct upload of new files and explicit
 *     upload of files by a URL isn't supported.
 * @param canStop Pass True to show the user a button to stop further drafts. The bot will receive
 *     an Update 'stopped_message_generation' if the user presses the button.
 * @param keepOnStop Pass True to keep the draft in the chat when the button is pressed. The draft
 *     will still disappear after a short time or if the bot sends a message. To fully preserve the
 *     partial draft, the bot should send it as a new message.
 * @see <a href="https://core.telegram.org/bots/api#sendrichmessagedraft">sendRichMessageDraft in the Bot API</a>
 */
public record SendRichMessageDraft(
    @JsonProperty("chat_id") long chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("draft_id") long draftId,
    @JsonProperty("rich_message") InputRichMessage richMessage,
    @JsonProperty("can_stop") @Nullable Boolean canStop,
    @JsonProperty("keep_on_stop") @Nullable Boolean keepOnStop
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "sendRichMessageDraft";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static SendRichMessageDraft of(long chatId, long draftId, InputRichMessage richMessage) {
        return new SendRichMessageDraft(chatId, null, draftId, richMessage, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendRichMessageDraft answer(Message message, long draftId, InputRichMessage richMessage) {
        return new SendRichMessageDraft(message.chat().id(), ReplyTarget.messageThreadId(message), draftId, richMessage, null, null);
    }

    public SendRichMessageDraft withChatId(long chatId) {
        return new SendRichMessageDraft(chatId, messageThreadId, draftId, richMessage, canStop, keepOnStop);
    }

    public SendRichMessageDraft withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendRichMessageDraft(chatId, messageThreadId, draftId, richMessage, canStop, keepOnStop);
    }

    public SendRichMessageDraft withDraftId(long draftId) {
        return new SendRichMessageDraft(chatId, messageThreadId, draftId, richMessage, canStop, keepOnStop);
    }

    public SendRichMessageDraft withRichMessage(InputRichMessage richMessage) {
        return new SendRichMessageDraft(chatId, messageThreadId, draftId, richMessage, canStop, keepOnStop);
    }

    public SendRichMessageDraft withCanStop(@Nullable Boolean canStop) {
        return new SendRichMessageDraft(chatId, messageThreadId, draftId, richMessage, canStop, keepOnStop);
    }

    public SendRichMessageDraft withKeepOnStop(@Nullable Boolean keepOnStop) {
        return new SendRichMessageDraft(chatId, messageThreadId, draftId, richMessage, canStop, keepOnStop);
    }
}
