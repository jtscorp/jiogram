package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.Message;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.ReplyMarkup;
import io.jiogram.types.ReplyParameters;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to send again a shared widget created by the bot. Currently, in the production
 * environment, widgets can be sent only to private chats, and sent widgets automatically have
 * protected content and therefore can't be forwarded. On success, the sent Message is returned.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
 * @param messageThreadId Unique identifier for the target message thread (topic) of a forum; for
 *     forum supergroups and private chats of bots with forum topic mode enabled only
 * @param widgetId Unique identifier of the shared widget
 * @param chatData Data of the widget, which is specific to the message, 0-1024 bytes
 * @param caption Widget caption, 0-1024 characters after entities parsing
 * @param parseMode Mode for parsing entities in the widget caption. See formatting options for more
 *     details.
 * @param captionEntities A JSON-serialized list of special entities that appear in the caption,
 *     which can be specified instead of parse_mode
 * @param showCaptionAboveMedia Pass True if the caption must be shown above the widget
 * @param disableNotification Sends the message silently. Users will receive a notification with no
 *     sound.
 * @param protectContent Protects the contents of the sent message from forwarding and saving
 * @param allowPaidBroadcast Pass True to allow up to 1000 messages per second, ignoring
 *     broadcasting limits for a fee of 0.1 Telegram Stars per message. The relevant Stars will be
 *     withdrawn from the bot's balance.
 * @param messageEffectId Unique identifier of the message effect to be added to the message; for
 *     private chats only
 * @param replyParameters Description of the message to reply to
 * @param replyMarkup Additional interface options. A JSON-serialized object for an inline keyboard,
 *     custom reply keyboard, instructions to remove a reply keyboard or to force a reply from the
 *     user.
 * @see <a href="https://core.telegram.org/bots/api#sendsharedwidget">sendSharedWidget in the Bot API</a>
 */
public record SendSharedWidget(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("widget_id") String widgetId,
    @JsonProperty("chat_data") @Nullable String chatData,
    @JsonProperty("caption") @Nullable String caption,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
    @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
    @JsonProperty("disable_notification") @Nullable Boolean disableNotification,
    @JsonProperty("protect_content") @Nullable Boolean protectContent,
    @JsonProperty("allow_paid_broadcast") @Nullable Boolean allowPaidBroadcast,
    @JsonProperty("message_effect_id") @Nullable String messageEffectId,
    @JsonProperty("reply_parameters") @Nullable ReplyParameters replyParameters,
    @JsonProperty("reply_markup") @Nullable ReplyMarkup replyMarkup
) implements TelegramMethod<Message> {

    @Override
    public String apiMethod() {
        return "sendSharedWidget";
    }

    @Override
    public String apiReturnType() {
        return "Message";
    }

    public static SendSharedWidget of(ChatId chatId, String widgetId) {
        return new SendSharedWidget(chatId, null, widgetId, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendSharedWidget answer(Message message, String widgetId) {
        return new SendSharedWidget(ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), widgetId, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Like {@code answer}, as a reply to {@code message}.
     */
    public static SendSharedWidget reply(Message message, String widgetId) {
        return new SendSharedWidget(ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), widgetId, null, null, null, null, null, null, null, null, null, ReplyTarget.replyTo(message), null);
    }

    public SendSharedWidget withChatId(ChatId chatId) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withWidgetId(String widgetId) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withChatData(@Nullable String chatData) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withCaption(@Nullable String caption) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withParseMode(@Nullable ParseMode parseMode) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withDisableNotification(@Nullable Boolean disableNotification) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withProtectContent(@Nullable Boolean protectContent) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withAllowPaidBroadcast(@Nullable Boolean allowPaidBroadcast) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withMessageEffectId(@Nullable String messageEffectId) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withReplyParameters(@Nullable ReplyParameters replyParameters) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendSharedWidget withReplyMarkup(@Nullable ReplyMarkup replyMarkup) {
        return new SendSharedWidget(chatId, messageThreadId, widgetId, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }
}
