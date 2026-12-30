package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.EphemeralMessageParameters;
import io.jiogram.types.LinkPreviewOptions;
import io.jiogram.types.Message;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.ReplyMarkup;
import io.jiogram.types.ReplyParameters;
import io.jiogram.types.SuggestedPostParameters;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to send text messages. On success, the sent Message is returned.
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
 * @param text Text of the message to be sent, 1-4096 characters after entities parsing
 * @param parseMode Mode for parsing entities in the message text. See formatting options for more
 *     details.
 * @param entities A JSON-serialized list of special entities that appear in message text, which can
 *     be specified instead of parse_mode
 * @param linkPreviewOptions Link preview generation options for the message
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
 * @see <a href="https://core.telegram.org/bots/api#sendmessage">sendMessage in the Bot API</a>
 */
public record SendMessage(
    @JsonProperty("business_connection_id") @Nullable String businessConnectionId,
    @JsonProperty("chat_id") @Nullable ChatId chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("direct_messages_topic_id") @Nullable Long directMessagesTopicId,
    @JsonProperty("ephemeral_message_parameters") @Nullable EphemeralMessageParameters ephemeralMessageParameters,
    @JsonProperty("text") String text,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("entities") @Nullable List<MessageEntity> entities,
    @JsonProperty("link_preview_options") @Nullable LinkPreviewOptions linkPreviewOptions,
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
        return "sendMessage";
    }

    @Override
    public String apiReturnType() {
        return "Message";
    }

    public static SendMessage of(String text) {
        return new SendMessage(null, null, null, null, null, text, null, null, null, null, null, null, null, null, null, null);
    }

    public static SendMessage of(ChatId chatId, String text) {
        return new SendMessage(null, chatId, null, null, null, text, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendMessage answer(Message message, String text) {
        return new SendMessage(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, text, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Like {@code answer}, as a reply to {@code message}.
     */
    public static SendMessage reply(Message message, String text) {
        return new SendMessage(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, text, null, null, null, null, null, null, null, null, ReplyTarget.replyTo(message), null);
    }

    public SendMessage withBusinessConnectionId(@Nullable String businessConnectionId) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withChatId(@Nullable ChatId chatId) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withDirectMessagesTopicId(@Nullable Long directMessagesTopicId) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withEphemeralMessageParameters(@Nullable EphemeralMessageParameters ephemeralMessageParameters) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withText(String text) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withParseMode(@Nullable ParseMode parseMode) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withEntities(@Nullable List<MessageEntity> entities) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withLinkPreviewOptions(@Nullable LinkPreviewOptions linkPreviewOptions) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withDisableNotification(@Nullable Boolean disableNotification) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withProtectContent(@Nullable Boolean protectContent) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withAllowPaidBroadcast(@Nullable Boolean allowPaidBroadcast) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withMessageEffectId(@Nullable String messageEffectId) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withSuggestedPostParameters(@Nullable SuggestedPostParameters suggestedPostParameters) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withReplyParameters(@Nullable ReplyParameters replyParameters) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendMessage withReplyMarkup(@Nullable ReplyMarkup replyMarkup) {
        return new SendMessage(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, text, parseMode, entities, linkPreviewOptions, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }
}
