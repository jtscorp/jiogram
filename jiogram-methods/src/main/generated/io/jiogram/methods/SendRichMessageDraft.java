package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichMessage;
import io.jiogram.types.Message;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to stream a partial rich message to a user while the message is being generated.
 * Note that the streamed draft is ephemeral and acts as a temporary 30-second preview - once the
 * output is finalized, you must call sendRichMessage with the complete message to persist it in the
 * user's chat. Returns True on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#sendrichmessagedraft">sendRichMessageDraft in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SendRichMessageDraft implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final long chatId;

    @JsonProperty("message_thread_id")
    private final @Nullable Long messageThreadId;

    @JsonProperty("draft_id")
    private final long draftId;

    @JsonProperty("rich_message")
    private final InputRichMessage richMessage;

    @JsonProperty("can_stop")
    private final @Nullable Boolean canStop;

    @JsonProperty("keep_on_stop")
    private final @Nullable Boolean keepOnStop;

    /**
     * Creates a new {@code SendRichMessageDraft} instance.
     *
     * @param chatId Unique identifier for the target private chat
     * @param messageThreadId Unique identifier for the target message thread
     * @param draftId Unique identifier of the message draft; must be non-zero. Changes to drafts
     *     with the same identifier are animated. Otherwise, the draft is replaced without
     *     animation.
     * @param richMessage The partial message to be streamed. Direct upload of new files and
     *     explicit upload of files by a URL isn't supported.
     * @param canStop Pass True to show the user a button to stop further drafts. The bot will
     *     receive an Update 'stopped_message_generation' if the user presses the button.
     * @param keepOnStop Pass True to keep the draft in the chat when the button is pressed. The
     *     draft will still disappear after a short time or if the bot sends a message. To fully
     *     preserve the partial draft, the bot should send it as a new message.
     */
    @JsonCreator
    public SendRichMessageDraft(
            @JsonProperty("chat_id") long chatId,
            @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
            @JsonProperty("draft_id") long draftId,
            @JsonProperty("rich_message") InputRichMessage richMessage,
            @JsonProperty("can_stop") @Nullable Boolean canStop,
            @JsonProperty("keep_on_stop") @Nullable Boolean keepOnStop) {
        this.chatId = chatId;
        this.messageThreadId = messageThreadId;
        this.draftId = draftId;
        this.richMessage = richMessage;
        this.canStop = canStop;
        this.keepOnStop = keepOnStop;
    }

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

    /**
     * Unique identifier for the target private chat
     */
    public long chatId() {
        return chatId;
    }

    /**
     * Unique identifier for the target message thread
     */
    public @Nullable Long messageThreadId() {
        return messageThreadId;
    }

    /**
     * Unique identifier of the message draft; must be non-zero. Changes to drafts with the same
     * identifier are animated. Otherwise, the draft is replaced without animation.
     */
    public long draftId() {
        return draftId;
    }

    /**
     * The partial message to be streamed. Direct upload of new files and explicit upload of files
     * by a URL isn't supported.
     */
    public InputRichMessage richMessage() {
        return richMessage;
    }

    /**
     * Pass True to show the user a button to stop further drafts. The bot will receive an Update
     * 'stopped_message_generation' if the user presses the button.
     */
    public @Nullable Boolean canStop() {
        return canStop;
    }

    /**
     * Pass True to keep the draft in the chat when the button is pressed. The draft will still
     * disappear after a short time or if the bot sends a message. To fully preserve the partial
     * draft, the bot should send it as a new message.
     */
    public @Nullable Boolean keepOnStop() {
        return keepOnStop;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SendRichMessageDraft)) {
            return false;
        }
        SendRichMessageDraft that = (SendRichMessageDraft) o;
        return this.chatId == that.chatId
                && Objects.equals(this.messageThreadId, that.messageThreadId)
                && this.draftId == that.draftId
                && Objects.equals(this.richMessage, that.richMessage)
                && Objects.equals(this.canStop, that.canStop)
                && Objects.equals(this.keepOnStop, that.keepOnStop);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.messageThreadId, this.draftId, this.richMessage, this.canStop, this.keepOnStop);
    }

    @Override
    public String toString() {
        return "SendRichMessageDraft[chatId=" + this.chatId
                + ", messageThreadId=" + this.messageThreadId
                + ", draftId=" + this.draftId
                + ", richMessage=" + this.richMessage
                + ", canStop=" + this.canStop
                + ", keepOnStop=" + this.keepOnStop
                + "]";
    }
}
