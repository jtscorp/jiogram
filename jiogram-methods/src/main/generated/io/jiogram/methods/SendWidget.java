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
 * Use this method to send a message with an HTML widget. Currently, in the production environment,
 * widgets can be sent only to private chats, and sent widgets automatically have protected content
 * and therefore can't be forwarded. On success, the sent Message is returned.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
 * @param messageThreadId Unique identifier for the target message thread (topic) of a forum; for
 *     forum supergroups and private chats of bots with forum topic mode enabled only
 * @param html HTML code of the widget, 1-32768 bytes. The code must not exceed 4096 bytes when
 *     compressed by zlib with the maximum compression level.
 * @param width Width of the widget in logical pixels; omit if the widget must occupy the whole
 *     width of the message bubble. The width is clamped by the app to the range from 200 to the
 *     maximum width of the message bubble.
 * @param height Height of the widget in logical pixels; omit if the height of the widget isn't
 *     fixed. The height is clamped by the app to the range 50-600.
 * @param publicData Public data of the widget, 0-1024 bytes, which will be available wherever the
 *     widget is shown. If the widget is shared, then all messages with it will have the same public
 *     data.
 * @param chatData Data of the widget, which is specific to the message, 0-1024 bytes
 * @param caption Widget caption, 0-1024 characters after entities parsing
 * @param parseMode Mode for parsing entities in the widget caption. See formatting options for more
 *     details.
 * @param captionEntities A JSON-serialized list of special entities that appear in the caption,
 *     which can be specified instead of parse_mode
 * @param showCaptionAboveMedia Pass True if the caption must be shown above the widget
 * @param allowQueries Pass True to allow the widget to send queries to the bot
 * @param isShared Pass True to create a shared widget, which can be sent again using the method
 *     sendSharedWidget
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
 * @see <a href="https://core.telegram.org/bots/api#sendwidget">sendWidget in the Bot API</a>
 */
public record SendWidget(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("html") String html,
    @JsonProperty("width") @Nullable Long width,
    @JsonProperty("height") @Nullable Long height,
    @JsonProperty("public_data") @Nullable String publicData,
    @JsonProperty("chat_data") @Nullable String chatData,
    @JsonProperty("caption") @Nullable String caption,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
    @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
    @JsonProperty("allow_queries") @Nullable Boolean allowQueries,
    @JsonProperty("is_shared") @Nullable Boolean isShared,
    @JsonProperty("disable_notification") @Nullable Boolean disableNotification,
    @JsonProperty("protect_content") @Nullable Boolean protectContent,
    @JsonProperty("allow_paid_broadcast") @Nullable Boolean allowPaidBroadcast,
    @JsonProperty("message_effect_id") @Nullable String messageEffectId,
    @JsonProperty("reply_parameters") @Nullable ReplyParameters replyParameters,
    @JsonProperty("reply_markup") @Nullable ReplyMarkup replyMarkup
) implements TelegramMethod<Message> {

    @Override
    public String apiMethod() {
        return "sendWidget";
    }

    @Override
    public String apiReturnType() {
        return "Message";
    }

    public static SendWidget of(ChatId chatId, String html) {
        return new SendWidget(chatId, null, html, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendWidget answer(Message message, String html) {
        return new SendWidget(ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), html, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Like {@code answer}, as a reply to {@code message}.
     */
    public static SendWidget reply(Message message, String html) {
        return new SendWidget(ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), html, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ReplyTarget.replyTo(message), null);
    }

    public SendWidget withChatId(ChatId chatId) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withHtml(String html) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withWidth(@Nullable Long width) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withHeight(@Nullable Long height) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withPublicData(@Nullable String publicData) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withChatData(@Nullable String chatData) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withCaption(@Nullable String caption) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withParseMode(@Nullable ParseMode parseMode) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withAllowQueries(@Nullable Boolean allowQueries) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withIsShared(@Nullable Boolean isShared) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withDisableNotification(@Nullable Boolean disableNotification) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withProtectContent(@Nullable Boolean protectContent) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withAllowPaidBroadcast(@Nullable Boolean allowPaidBroadcast) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withMessageEffectId(@Nullable String messageEffectId) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withReplyParameters(@Nullable ReplyParameters replyParameters) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }

    public SendWidget withReplyMarkup(@Nullable ReplyMarkup replyMarkup) {
        return new SendWidget(chatId, messageThreadId, html, width, height, publicData, chatData, caption, parseMode, captionEntities, showCaptionAboveMedia, allowQueries, isShared, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, replyParameters, replyMarkup);
    }
}
