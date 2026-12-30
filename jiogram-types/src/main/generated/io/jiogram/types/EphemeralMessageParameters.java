package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * @see <a href="https://core.telegram.org/bots/api#ephemeralmessageparameters">EphemeralMessageParameters in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EphemeralMessageParameters {

    @JsonProperty("receiver_user_id")
    private final @Nullable Long receiverUserId;

    @JsonProperty("callback_query_id")
    private final @Nullable String callbackQueryId;

    @JsonProperty("replace_callback_query_message")
    private final @Nullable Boolean replaceCallbackQueryMessage;

    /**
     * Creates a new {@code EphemeralMessageParameters} instance.
     *
     * @param receiverUserId Identifier of the user who will receive the message; required unless
     *     the message is sent as an ephemeral reply to a callback query. If omitted, then the
     *     parameter chat_id of the method is ignored. If specified together with callback_query_id,
     *     then it must be the identifier of the user who pressed the button. Must be omitted for
     *     messages sent in chats where the bot isn't a member, unless the message is a reply to an
     *     ephemeral message. It is not guaranteed that the user will receive the message,
     *     especially if they are offline. See here for more details.
     * @param callbackQueryId Identifier of the callback query which triggered the message, if any.
     *     If specified and receiver_user_id is omitted, then the message is sent as an ephemeral
     *     reply to the callback query and will be shown only to the user who pressed the button.
     *     Ephemeral replies can't be sent to callback queries from messages in channel direct
     *     messages chats. The bot must still answer the callback query using answerCallbackQuery.
     * @param replaceCallbackQueryMessage Pass True if the ephemeral message must be shown in place
     *     of the original message. Must be False for callback queries from ephemeral messages,
     *     which must be edited using regular editEphemeralMessage… methods.
     */
    @JsonCreator
    public EphemeralMessageParameters(
            @JsonProperty("receiver_user_id") @Nullable Long receiverUserId,
            @JsonProperty("callback_query_id") @Nullable String callbackQueryId,
            @JsonProperty("replace_callback_query_message") @Nullable Boolean replaceCallbackQueryMessage) {
        this.receiverUserId = receiverUserId;
        this.callbackQueryId = callbackQueryId;
        this.replaceCallbackQueryMessage = replaceCallbackQueryMessage;
    }

    public static EphemeralMessageParameters of() {
        return new EphemeralMessageParameters(null, null, null);
    }

    /**
     * Identifier of the user who will receive the message; required unless the message is sent as
     * an ephemeral reply to a callback query. If omitted, then the parameter chat_id of the method
     * is ignored. If specified together with callback_query_id, then it must be the identifier of
     * the user who pressed the button. Must be omitted for messages sent in chats where the bot
     * isn't a member, unless the message is a reply to an ephemeral message. It is not guaranteed
     * that the user will receive the message, especially if they are offline. See here for more
     * details.
     */
    public @Nullable Long receiverUserId() {
        return receiverUserId;
    }

    /**
     * Identifier of the callback query which triggered the message, if any. If specified and
     * receiver_user_id is omitted, then the message is sent as an ephemeral reply to the callback
     * query and will be shown only to the user who pressed the button. Ephemeral replies can't be
     * sent to callback queries from messages in channel direct messages chats. The bot must still
     * answer the callback query using answerCallbackQuery.
     */
    public @Nullable String callbackQueryId() {
        return callbackQueryId;
    }

    /**
     * Pass True if the ephemeral message must be shown in place of the original message. Must be
     * False for callback queries from ephemeral messages, which must be edited using regular
     * editEphemeralMessage… methods.
     */
    public @Nullable Boolean replaceCallbackQueryMessage() {
        return replaceCallbackQueryMessage;
    }

    public EphemeralMessageParameters withReceiverUserId(@Nullable Long receiverUserId) {
        return new EphemeralMessageParameters(receiverUserId, callbackQueryId, replaceCallbackQueryMessage);
    }

    public EphemeralMessageParameters withCallbackQueryId(@Nullable String callbackQueryId) {
        return new EphemeralMessageParameters(receiverUserId, callbackQueryId, replaceCallbackQueryMessage);
    }

    public EphemeralMessageParameters withReplaceCallbackQueryMessage(@Nullable Boolean replaceCallbackQueryMessage) {
        return new EphemeralMessageParameters(receiverUserId, callbackQueryId, replaceCallbackQueryMessage);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EphemeralMessageParameters)) {
            return false;
        }
        EphemeralMessageParameters that = (EphemeralMessageParameters) o;
        return Objects.equals(this.receiverUserId, that.receiverUserId)
                && Objects.equals(this.callbackQueryId, that.callbackQueryId)
                && Objects.equals(this.replaceCallbackQueryMessage, that.replaceCallbackQueryMessage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.receiverUserId, this.callbackQueryId, this.replaceCallbackQueryMessage);
    }

    @Override
    public String toString() {
        return "EphemeralMessageParameters[receiverUserId=" + this.receiverUserId
                + ", callbackQueryId=" + this.callbackQueryId
                + ", replaceCallbackQueryMessage=" + this.replaceCallbackQueryMessage
                + "]";
    }
}
