package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.Message;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.ReplyMarkup;
import io.jiogram.types.ReplyParameters;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to send a message with an HTML widget. Currently, in the production environment,
 * widgets can be sent only to private chats, and sent widgets automatically have protected content
 * and therefore can't be forwarded. On success, the sent Message is returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#sendwidget">sendWidget in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SendWidget implements TelegramMethod<Message> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("message_thread_id")
    private final @Nullable Long messageThreadId;

    @JsonProperty("html")
    private final String html;

    @JsonProperty("width")
    private final @Nullable Long width;

    @JsonProperty("height")
    private final @Nullable Long height;

    @JsonProperty("public_data")
    private final @Nullable String publicData;

    @JsonProperty("chat_data")
    private final @Nullable String chatData;

    @JsonProperty("caption")
    private final @Nullable String caption;

    @JsonProperty("parse_mode")
    private final @Nullable ParseMode parseMode;

    @JsonProperty("caption_entities")
    private final @Nullable List<MessageEntity> captionEntities;

    @JsonProperty("show_caption_above_media")
    private final @Nullable Boolean showCaptionAboveMedia;

    @JsonProperty("allow_queries")
    private final @Nullable Boolean allowQueries;

    @JsonProperty("is_shared")
    private final @Nullable Boolean isShared;

    @JsonProperty("disable_notification")
    private final @Nullable Boolean disableNotification;

    @JsonProperty("protect_content")
    private final @Nullable Boolean protectContent;

    @JsonProperty("allow_paid_broadcast")
    private final @Nullable Boolean allowPaidBroadcast;

    @JsonProperty("message_effect_id")
    private final @Nullable String messageEffectId;

    @JsonProperty("reply_parameters")
    private final @Nullable ReplyParameters replyParameters;

    @JsonProperty("reply_markup")
    private final @Nullable ReplyMarkup replyMarkup;

    /**
     * Creates a new {@code SendWidget} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param messageThreadId Unique identifier for the target message thread (topic) of a forum;
     *     for forum supergroups and private chats of bots with forum topic mode enabled only
     * @param html HTML code of the widget, 1-32768 bytes. The code must not exceed 4096 bytes when
     *     compressed by zlib with the maximum compression level.
     * @param width Width of the widget in logical pixels; omit if the widget must occupy the whole
     *     width of the message bubble. The width is clamped by the app to the range from 200 to the
     *     maximum width of the message bubble.
     * @param height Height of the widget in logical pixels; omit if the height of the widget isn't
     *     fixed. The height is clamped by the app to the range 50-600.
     * @param publicData Public data of the widget, 0-1024 bytes, which will be available wherever
     *     the widget is shown. If the widget is shared, then all messages with it will have the
     *     same public data.
     * @param chatData Data of the widget, which is specific to the message, 0-1024 bytes
     * @param caption Widget caption, 0-1024 characters after entities parsing
     * @param parseMode Mode for parsing entities in the widget caption. See formatting options for
     *     more details.
     * @param captionEntities A JSON-serialized list of special entities that appear in the caption,
     *     which can be specified instead of parse_mode
     * @param showCaptionAboveMedia Pass True if the caption must be shown above the widget
     * @param allowQueries Pass True to allow the widget to send queries to the bot
     * @param isShared Pass True to create a shared widget, which can be sent again using the method
     *     sendSharedWidget
     * @param disableNotification Sends the message silently. Users will receive a notification with
     *     no sound.
     * @param protectContent Protects the contents of the sent message from forwarding and saving
     * @param allowPaidBroadcast Pass True to allow up to 1000 messages per second, ignoring
     *     broadcasting limits for a fee of 0.1 Telegram Stars per message. The relevant Stars will
     *     be withdrawn from the bot's balance.
     * @param messageEffectId Unique identifier of the message effect to be added to the message;
     *     for private chats only
     * @param replyParameters Description of the message to reply to
     * @param replyMarkup Additional interface options. A JSON-serialized object for an inline
     *     keyboard, custom reply keyboard, instructions to remove a reply keyboard or to force a
     *     reply from the user.
     */
    @JsonCreator
    public SendWidget(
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
            @JsonProperty("reply_markup") @Nullable ReplyMarkup replyMarkup) {
        this.chatId = chatId;
        this.messageThreadId = messageThreadId;
        this.html = html;
        this.width = width;
        this.height = height;
        this.publicData = publicData;
        this.chatData = chatData;
        this.caption = caption;
        this.parseMode = parseMode;
        this.captionEntities = captionEntities;
        this.showCaptionAboveMedia = showCaptionAboveMedia;
        this.allowQueries = allowQueries;
        this.isShared = isShared;
        this.disableNotification = disableNotification;
        this.protectContent = protectContent;
        this.allowPaidBroadcast = allowPaidBroadcast;
        this.messageEffectId = messageEffectId;
        this.replyParameters = replyParameters;
        this.replyMarkup = replyMarkup;
    }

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

    /**
     * Unique identifier for the target chat or username of the target supergroup in the format
     * &#64;username
     */
    public ChatId chatId() {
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
     * HTML code of the widget, 1-32768 bytes. The code must not exceed 4096 bytes when compressed
     * by zlib with the maximum compression level.
     */
    public String html() {
        return html;
    }

    /**
     * Width of the widget in logical pixels; omit if the widget must occupy the whole width of the
     * message bubble. The width is clamped by the app to the range from 200 to the maximum width of
     * the message bubble.
     */
    public @Nullable Long width() {
        return width;
    }

    /**
     * Height of the widget in logical pixels; omit if the height of the widget isn't fixed. The
     * height is clamped by the app to the range 50-600.
     */
    public @Nullable Long height() {
        return height;
    }

    /**
     * Public data of the widget, 0-1024 bytes, which will be available wherever the widget is
     * shown. If the widget is shared, then all messages with it will have the same public data.
     */
    public @Nullable String publicData() {
        return publicData;
    }

    /**
     * Data of the widget, which is specific to the message, 0-1024 bytes
     */
    public @Nullable String chatData() {
        return chatData;
    }

    /**
     * Widget caption, 0-1024 characters after entities parsing
     */
    public @Nullable String caption() {
        return caption;
    }

    /**
     * Mode for parsing entities in the widget caption. See formatting options for more details.
     */
    public @Nullable ParseMode parseMode() {
        return parseMode;
    }

    /**
     * A JSON-serialized list of special entities that appear in the caption, which can be specified
     * instead of parse_mode
     */
    public @Nullable List<MessageEntity> captionEntities() {
        return captionEntities;
    }

    /**
     * Pass True if the caption must be shown above the widget
     */
    public @Nullable Boolean showCaptionAboveMedia() {
        return showCaptionAboveMedia;
    }

    /**
     * Pass True to allow the widget to send queries to the bot
     */
    public @Nullable Boolean allowQueries() {
        return allowQueries;
    }

    /**
     * Pass True to create a shared widget, which can be sent again using the method
     * sendSharedWidget
     */
    public @Nullable Boolean isShared() {
        return isShared;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SendWidget)) {
            return false;
        }
        SendWidget that = (SendWidget) o;
        return Objects.equals(this.chatId, that.chatId)
                && Objects.equals(this.messageThreadId, that.messageThreadId)
                && Objects.equals(this.html, that.html)
                && Objects.equals(this.width, that.width)
                && Objects.equals(this.height, that.height)
                && Objects.equals(this.publicData, that.publicData)
                && Objects.equals(this.chatData, that.chatData)
                && Objects.equals(this.caption, that.caption)
                && Objects.equals(this.parseMode, that.parseMode)
                && Objects.equals(this.captionEntities, that.captionEntities)
                && Objects.equals(this.showCaptionAboveMedia, that.showCaptionAboveMedia)
                && Objects.equals(this.allowQueries, that.allowQueries)
                && Objects.equals(this.isShared, that.isShared)
                && Objects.equals(this.disableNotification, that.disableNotification)
                && Objects.equals(this.protectContent, that.protectContent)
                && Objects.equals(this.allowPaidBroadcast, that.allowPaidBroadcast)
                && Objects.equals(this.messageEffectId, that.messageEffectId)
                && Objects.equals(this.replyParameters, that.replyParameters)
                && Objects.equals(this.replyMarkup, that.replyMarkup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.messageThreadId, this.html, this.width, this.height, this.publicData, this.chatData, this.caption, this.parseMode, this.captionEntities, this.showCaptionAboveMedia, this.allowQueries, this.isShared, this.disableNotification, this.protectContent, this.allowPaidBroadcast, this.messageEffectId, this.replyParameters, this.replyMarkup);
    }

    @Override
    public String toString() {
        return "SendWidget[chatId=" + this.chatId
                + ", messageThreadId=" + this.messageThreadId
                + ", html=" + this.html
                + ", width=" + this.width
                + ", height=" + this.height
                + ", publicData=" + this.publicData
                + ", chatData=" + this.chatData
                + ", caption=" + this.caption
                + ", parseMode=" + this.parseMode
                + ", captionEntities=" + this.captionEntities
                + ", showCaptionAboveMedia=" + this.showCaptionAboveMedia
                + ", allowQueries=" + this.allowQueries
                + ", isShared=" + this.isShared
                + ", disableNotification=" + this.disableNotification
                + ", protectContent=" + this.protectContent
                + ", allowPaidBroadcast=" + this.allowPaidBroadcast
                + ", messageEffectId=" + this.messageEffectId
                + ", replyParameters=" + this.replyParameters
                + ", replyMarkup=" + this.replyMarkup
                + "]";
    }
}
