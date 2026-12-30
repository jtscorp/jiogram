package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.EphemeralMessageParameters;
import io.jiogram.types.InputRichMessage;
import io.jiogram.types.Message;
import io.jiogram.types.ReplyMarkup;
import io.jiogram.types.ReplyParameters;
import io.jiogram.types.SuggestedPostParameters;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to send rich messages. If the message contains a block with a media element, then
 * the bot must have the right to send the media to the chat. On success, the sent Message is
 * returned.
 *
 * @param businessConnectionId Unique identifier of the business connection on behalf of which the
 *     message will be sent. Bot can send rich messages on behalf of a business account only if the
 *     corresponding user can send rich messages.
 * @param chatId Unique identifier for the target chat or username of the target bot, supergroup, or
 *     channel in the format &#64;username; required unless the message is sent as an ephemeral
 *     reply to a callback query
 * @param messageThreadId Unique identifier for the target message thread (topic) of a forum; for
 *     forum supergroups and private chats of bots with forum topic mode enabled only
 * @param directMessagesTopicId Identifier of the direct messages topic to which the message will be
 *     sent; required if the message is sent to a direct messages chat
 * @param ephemeralMessageParameters A JSON-serialized object containing the parameters of the
 *     ephemeral message to send
 * @param richMessage The message to be sent
 * @param disableNotification Sends the message silently. Users will receive a notification with no
 *     sound.
 * @param protectContent Protects the contents of the sent message from forwarding and saving
 * @param allowPaidBroadcast Pass True to allow up to 1000 messages per second, ignoring
 *     broadcasting limits for a fee of 0.1 Telegram Stars per message. The relevant Stars will be
 *     withdrawn from the bot's balance.
 * @param messageEffectId Unique identifier of the message effect to be added to the message; for
 *     private chats only
 * @param suggestedPostParameters A JSON-serialized object containing the parameters of the
 *     suggested post to send; for direct messages chats only. If the message is sent as a reply to
 *     another suggested post, then that suggested post is automatically declined.
 * @param replyParameters Description of the message to reply to
 * @param replyMarkup Additional interface options. A JSON-serialized object for an inline keyboard,
 *     custom reply keyboard, instructions to remove a reply keyboard or to force a reply from the
 *     user.
 * @see <a href="https://core.telegram.org/bots/api#sendrichmessage">sendRichMessage in the Bot API</a>
 */
public record SendRichMessage(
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
    @JsonProperty("reply_markup") @Nullable ReplyMarkup replyMarkup
) implements TelegramMethod<Message> {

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
}
