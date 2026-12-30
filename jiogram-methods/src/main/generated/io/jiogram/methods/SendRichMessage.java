package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.EphemeralMessageParameters;
import io.jiogram.types.InputRichMessage;
import io.jiogram.types.Message;
import io.jiogram.types.ReplyMarkup;
import io.jiogram.types.ReplyParameters;
import io.jiogram.types.SuggestedPostParameters;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to send rich messages. If the message contains a block with a media element, then
 * the bot must have the right to send the media to the chat. On success, the sent Message is
 * returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#sendrichmessage">sendRichMessage in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SendRichMessage implements TelegramMethod<Message> {

    @JsonProperty("business_connection_id")
    private final @Nullable String businessConnectionId;

    @JsonProperty("chat_id")
    private final @Nullable ChatId chatId;

    @JsonProperty("message_thread_id")
    private final @Nullable Long messageThreadId;

    @JsonProperty("direct_messages_topic_id")
    private final @Nullable Long directMessagesTopicId;

    @JsonProperty("ephemeral_message_parameters")
    private final @Nullable EphemeralMessageParameters ephemeralMessageParameters;

    @JsonProperty("rich_message")
    private final InputRichMessage richMessage;

    @JsonProperty("disable_notification")
    private final @Nullable Boolean disableNotification;

    @JsonProperty("protect_content")
    private final @Nullable Boolean protectContent;

    @JsonProperty("allow_paid_broadcast")
    private final @Nullable Boolean allowPaidBroadcast;

    @JsonProperty("message_effect_id")
    private final @Nullable String messageEffectId;

    @JsonProperty("suggested_post_parameters")
    private final @Nullable SuggestedPostParameters suggestedPostParameters;

    @JsonProperty("reply_parameters")
    private final @Nullable ReplyParameters replyParameters;

    @JsonProperty("reply_markup")
    private final @Nullable ReplyMarkup replyMarkup;

    /**
     * Creates a new {@code SendRichMessage} instance.
     *
     * @param businessConnectionId Unique identifier of the business connection on behalf of which
     *     the message will be sent. Bot can send rich messages on behalf of a business account only
     *     if the corresponding user can send rich messages.
     * @param chatId Unique identifier for the target chat or username of the target bot,
     *     supergroup, or channel in the format &#64;username; required unless the message is sent
     *     as an ephemeral reply to a callback query
     * @param messageThreadId Unique identifier for the target message thread (topic) of a forum;
     *     for forum supergroups and private chats of bots with forum topic mode enabled only
     * @param directMessagesTopicId Identifier of the direct messages topic to which the message
     *     will be sent; required if the message is sent to a direct messages chat
     * @param ephemeralMessageParameters A JSON-serialized object containing the parameters of the
     *     ephemeral message to send
     * @param richMessage The message to be sent
     * @param disableNotification Sends the message silently. Users will receive a notification with
     *     no sound.
     * @param protectContent Protects the contents of the sent message from forwarding and saving
     * @param allowPaidBroadcast Pass True to allow up to 1000 messages per second, ignoring
     *     broadcasting limits for a fee of 0.1 Telegram Stars per message. The relevant Stars will
     *     be withdrawn from the bot's balance.
     * @param messageEffectId Unique identifier of the message effect to be added to the message;
     *     for private chats only
     * @param suggestedPostParameters A JSON-serialized object containing the parameters of the
     *     suggested post to send; for direct messages chats only. If the message is sent as a reply
     *     to another suggested post, then that suggested post is automatically declined.
     * @param replyParameters Description of the message to reply to
     * @param replyMarkup Additional interface options. A JSON-serialized object for an inline
     *     keyboard, custom reply keyboard, instructions to remove a reply keyboard or to force a
     *     reply from the user.
     */
    @JsonCreator
    public SendRichMessage(
            @JsonProperty("business_connection_id") @Nullable String businessConnectionId,
            @JsonProperty("chat_id") @Nullable ChatId chatId,
            @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
            @JsonProperty("direct_messages_topic_id") @Nullable Long directMessagesTopicId,
            @JsonProperty("ephemeral_message_parameters") @Nullable EphemeralMessageParameters ephemeralMessageParameters,
            @JsonProperty("rich_message") InputRichMessage richMessage,
            @JsonProperty("disable_notification") @Nullable Boolean disableNotification,
            @JsonProperty("protect_content") @Nullable Boolean protectContent,
            @JsonProperty("allow_paid_broadcast") @Nullable Boolean allowPaidBroadcast,
            @JsonProperty("message_effect_id") @Nullable String messageEffectId,
            @JsonProperty("suggested_post_parameters") @Nullable SuggestedPostParameters suggestedPostParameters,
            @JsonProperty("reply_parameters") @Nullable ReplyParameters replyParameters,
            @JsonProperty("reply_markup") @Nullable ReplyMarkup replyMarkup) {
        this.businessConnectionId = businessConnectionId;
        this.chatId = chatId;
        this.messageThreadId = messageThreadId;
        this.directMessagesTopicId = directMessagesTopicId;
        this.ephemeralMessageParameters = ephemeralMessageParameters;
        this.richMessage = richMessage;
        this.disableNotification = disableNotification;
        this.protectContent = protectContent;
        this.allowPaidBroadcast = allowPaidBroadcast;
        this.messageEffectId = messageEffectId;
        this.suggestedPostParameters = suggestedPostParameters;
        this.replyParameters = replyParameters;
        this.replyMarkup = replyMarkup;
    }

    @Override
    public String apiMethod() {
        return "sendRichMessage";
    }

    @Override
    public String apiReturnType() {
        return "Message";
    }

    public static SendRichMessage of(InputRichMessage richMessage) {
        return new SendRichMessage(null, null, null, null, null, richMessage, null, null, null, null, null, null, null);
    }

    public static SendRichMessage of(ChatId chatId, InputRichMessage richMessage) {
        return new SendRichMessage(null, chatId, null, null, null, richMessage, null, null, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendRichMessage answer(Message message, InputRichMessage richMessage) {
        return new SendRichMessage(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, richMessage, null, null, null, null, null, null, null);
    }

    /**
     * Like {@code answer}, as a reply to {@code message}.
     */
    public static SendRichMessage reply(Message message, InputRichMessage richMessage) {
        return new SendRichMessage(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, richMessage, null, null, null, null, null, ReplyTarget.replyTo(message), null);
    }

    /**
     * Unique identifier of the business connection on behalf of which the message will be sent. Bot
     * can send rich messages on behalf of a business account only if the corresponding user can
     * send rich messages.
     */
    public @Nullable String businessConnectionId() {
        return businessConnectionId;
    }

    /**
     * Unique identifier for the target chat or username of the target bot, supergroup, or channel
     * in the format &#64;username; required unless the message is sent as an ephemeral reply to a
     * callback query
     */
    public @Nullable ChatId chatId() {
        return chatId;
    }

    /**
     * Unique identifier for the target message thread (topic) of a forum; for forum supergroups and
     * private chats of bots with forum topic mode enabled only
     */
    public @Nullable Long messageThreadId() {
        return messageThreadId;
    }

    /**
     * Identifier of the direct messages topic to which the message will be sent; required if the
     * message is sent to a direct messages chat
     */
    public @Nullable Long directMessagesTopicId() {
        return directMessagesTopicId;
    }

    /**
     * A JSON-serialized object containing the parameters of the ephemeral message to send
     */
    public @Nullable EphemeralMessageParameters ephemeralMessageParameters() {
        return ephemeralMessageParameters;
    }

    /**
     * The message to be sent
     */
    public InputRichMessage richMessage() {
        return richMessage;
    }

    /**
     * Sends the message silently. Users will receive a notification with no sound.
     */
    public @Nullable Boolean disableNotification() {
        return disableNotification;
    }

    /**
     * Protects the contents of the sent message from forwarding and saving
     */
    public @Nullable Boolean protectContent() {
        return protectContent;
    }

    /**
     * Pass True to allow up to 1000 messages per second, ignoring broadcasting limits for a fee of
     * 0.1 Telegram Stars per message. The relevant Stars will be withdrawn from the bot's balance.
     */
    public @Nullable Boolean allowPaidBroadcast() {
        return allowPaidBroadcast;
    }

    /**
     * Unique identifier of the message effect to be added to the message; for private chats only
     */
    public @Nullable String messageEffectId() {
        return messageEffectId;
    }

    /**
     * A JSON-serialized object containing the parameters of the suggested post to send; for direct
     * messages chats only. If the message is sent as a reply to another suggested post, then that
     * suggested post is automatically declined.
     */
    public @Nullable SuggestedPostParameters suggestedPostParameters() {
        return suggestedPostParameters;
    }

    /**
     * Description of the message to reply to
     */
    public @Nullable ReplyParameters replyParameters() {
        return replyParameters;
    }

    /**
     * Additional interface options. A JSON-serialized object for an inline keyboard, custom reply
     * keyboard, instructions to remove a reply keyboard or to force a reply from the user.
     */
    public @Nullable ReplyMarkup replyMarkup() {
        return replyMarkup;
    }

    public SendRichMessage withBusinessConnectionId(@Nullable String businessConnectionId) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withChatId(@Nullable ChatId chatId) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withDirectMessagesTopicId(@Nullable Long directMessagesTopicId) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withEphemeralMessageParameters(@Nullable EphemeralMessageParameters ephemeralMessageParameters) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withRichMessage(InputRichMessage richMessage) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withDisableNotification(@Nullable Boolean disableNotification) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withProtectContent(@Nullable Boolean protectContent) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withAllowPaidBroadcast(@Nullable Boolean allowPaidBroadcast) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withMessageEffectId(@Nullable String messageEffectId) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withSuggestedPostParameters(@Nullable SuggestedPostParameters suggestedPostParameters) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withReplyParameters(@Nullable ReplyParameters replyParameters) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendRichMessage withReplyMarkup(@Nullable ReplyMarkup replyMarkup) {
        return new SendRichMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, richMessage, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SendRichMessage)) {
            return false;
        }
        SendRichMessage that = (SendRichMessage) o;
        return Objects.equals(this.businessConnectionId, that.businessConnectionId)
                && Objects.equals(this.chatId, that.chatId)
                && Objects.equals(this.messageThreadId, that.messageThreadId)
                && Objects.equals(this.directMessagesTopicId, that.directMessagesTopicId)
                && Objects.equals(this.ephemeralMessageParameters, that.ephemeralMessageParameters)
                && Objects.equals(this.richMessage, that.richMessage)
                && Objects.equals(this.disableNotification, that.disableNotification)
                && Objects.equals(this.protectContent, that.protectContent)
                && Objects.equals(this.allowPaidBroadcast, that.allowPaidBroadcast)
                && Objects.equals(this.messageEffectId, that.messageEffectId)
                && Objects.equals(this.suggestedPostParameters, that.suggestedPostParameters)
                && Objects.equals(this.replyParameters, that.replyParameters)
                && Objects.equals(this.replyMarkup, that.replyMarkup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.businessConnectionId, this.chatId, this.messageThreadId, this.directMessagesTopicId, this.ephemeralMessageParameters, this.richMessage, this.disableNotification, this.protectContent, this.allowPaidBroadcast, this.messageEffectId, this.suggestedPostParameters, this.replyParameters, this.replyMarkup);
    }

    @Override
    public String toString() {
        return "SendRichMessage[businessConnectionId=" + this.businessConnectionId
                + ", chatId=" + this.chatId
                + ", messageThreadId=" + this.messageThreadId
                + ", directMessagesTopicId=" + this.directMessagesTopicId
                + ", ephemeralMessageParameters=" + this.ephemeralMessageParameters
                + ", richMessage=" + this.richMessage
                + ", disableNotification=" + this.disableNotification
                + ", protectContent=" + this.protectContent
                + ", allowPaidBroadcast=" + this.allowPaidBroadcast
                + ", messageEffectId=" + this.messageEffectId
                + ", suggestedPostParameters=" + this.suggestedPostParameters
                + ", replyParameters=" + this.replyParameters
                + ", replyMarkup=" + this.replyMarkup
                + "]";
    }
}
