package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.EphemeralMessageParameters;
import io.jiogram.types.Message;
import io.jiogram.types.ReplyMarkup;
import io.jiogram.types.ReplyParameters;
import io.jiogram.types.SuggestedPostParameters;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to send phone contacts. On success, the sent Message is returned.
 *
 * @param businessConnectionId Unique identifier of the business connection on behalf of which the
 *     message will be sent
 * @param chatId Unique identifier for the target chat or username of the target bot, supergroup, or
 *     channel in the format &#64;username; required unless the message is sent as an ephemeral
 *     reply to a callback query
 * @param messageThreadId Unique identifier for the target message thread (topic) of a forum; for
 *     forum supergroups and private chats of bots with forum topic mode enabled only
 * @param directMessagesTopicId Identifier of the direct messages topic to which the message will be
 *     sent; required if the message is sent to a direct messages chat
 * @param ephemeralMessageParameters A JSON-serialized object containing the parameters of the
 *     ephemeral message to send
 * @param phoneNumber Contact's phone number
 * @param firstName Contact's first name
 * @param lastName Contact's last name
 * @param vcard Additional data about the contact in the form of a vCard, 0-2048 bytes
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
 * @see <a href="https://core.telegram.org/bots/api#sendcontact">sendContact in the Bot API</a>
 */
public record SendContact(
    @JsonProperty("business_connection_id") @Nullable String businessConnectionId,
    @JsonProperty("chat_id") @Nullable ChatId chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("direct_messages_topic_id") @Nullable Long directMessagesTopicId,
    @JsonProperty("ephemeral_message_parameters") @Nullable EphemeralMessageParameters ephemeralMessageParameters,
    @JsonProperty("phone_number") String phoneNumber,
    @JsonProperty("first_name") String firstName,
    @JsonProperty("last_name") @Nullable String lastName,
    @JsonProperty("vcard") @Nullable String vcard,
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
        return "sendContact";
    }

    @Override
    public String apiReturnType() {
        return "Message";
    }

    public static SendContact of(String phoneNumber, String firstName) {
        return new SendContact(null, null, null, null, null, phoneNumber, firstName, null, null, null, null, null, null, null, null, null);
    }

    public static SendContact of(ChatId chatId, String phoneNumber, String firstName) {
        return new SendContact(null, chatId, null, null, null, phoneNumber, firstName, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendContact answer(Message message, String phoneNumber, String firstName) {
        return new SendContact(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, phoneNumber, firstName, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Like {@code answer}, as a reply to {@code message}.
     */
    public static SendContact reply(Message message, String phoneNumber, String firstName) {
        return new SendContact(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, phoneNumber, firstName, null, null, null, null, null, null, null, ReplyTarget.replyTo(message), null);
    }

    public SendContact withBusinessConnectionId(@Nullable String businessConnectionId) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withChatId(@Nullable ChatId chatId) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withDirectMessagesTopicId(@Nullable Long directMessagesTopicId) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withEphemeralMessageParameters(@Nullable EphemeralMessageParameters ephemeralMessageParameters) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withPhoneNumber(String phoneNumber) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withFirstName(String firstName) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withLastName(@Nullable String lastName) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withVcard(@Nullable String vcard) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withDisableNotification(@Nullable Boolean disableNotification) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withProtectContent(@Nullable Boolean protectContent) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withAllowPaidBroadcast(@Nullable Boolean allowPaidBroadcast) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withMessageEffectId(@Nullable String messageEffectId) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withSuggestedPostParameters(@Nullable SuggestedPostParameters suggestedPostParameters) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withReplyParameters(@Nullable ReplyParameters replyParameters) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendContact withReplyMarkup(@Nullable ReplyMarkup replyMarkup) {
        return new SendContact(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, phoneNumber, firstName, lastName, vcard, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }
}
