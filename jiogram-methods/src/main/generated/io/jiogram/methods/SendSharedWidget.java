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
 * Use this method to send again a shared widget created by the bot. Currently, in the production
 * environment, widgets can be sent only to private chats, and sent widgets automatically have
 * protected content and therefore can't be forwarded. On success, the sent Message is returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#sendsharedwidget">sendSharedWidget in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SendSharedWidget implements TelegramMethod<Message> {

    @JsonProperty("chat_id")
    private final ChatId chatId;

    @JsonProperty("message_thread_id")
    private final @Nullable Long messageThreadId;

    @JsonProperty("widget_id")
    private final String widgetId;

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
     * Creates a new {@code SendSharedWidget} instance.
     *
     * @param chatId Unique identifier for the target chat or username of the target supergroup in
     *     the format &#64;username
     * @param messageThreadId Unique identifier for the target message thread (topic) of a forum;
     *     for forum supergroups and private chats of bots with forum topic mode enabled only
     * @param widgetId Unique identifier of the shared widget
     * @param chatData Data of the widget, which is specific to the message, 0-1024 bytes
     * @param caption Widget caption, 0-1024 characters after entities parsing
     * @param parseMode Mode for parsing entities in the widget caption. See formatting options for
     *     more details.
     * @param captionEntities A JSON-serialized list of special entities that appear in the caption,
     *     which can be specified instead of parse_mode
     * @param showCaptionAboveMedia Pass True if the caption must be shown above the widget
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
    public SendSharedWidget(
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
            @JsonProperty("reply_markup") @Nullable ReplyMarkup replyMarkup) {
        this.chatId = chatId;
        this.messageThreadId = messageThreadId;
        this.widgetId = widgetId;
        this.chatData = chatData;
        this.caption = caption;
        this.parseMode = parseMode;
        this.captionEntities = captionEntities;
        this.showCaptionAboveMedia = showCaptionAboveMedia;
        this.disableNotification = disableNotification;
        this.protectContent = protectContent;
        this.allowPaidBroadcast = allowPaidBroadcast;
        this.messageEffectId = messageEffectId;
        this.replyParameters = replyParameters;
        this.replyMarkup = replyMarkup;
    }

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
     * Unique identifier of the shared widget
     */
    public String widgetId() {
        return widgetId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SendSharedWidget)) {
            return false;
        }
        SendSharedWidget that = (SendSharedWidget) o;
        return Objects.equals(this.chatId, that.chatId)
                && Objects.equals(this.messageThreadId, that.messageThreadId)
                && Objects.equals(this.widgetId, that.widgetId)
                && Objects.equals(this.chatData, that.chatData)
                && Objects.equals(this.caption, that.caption)
                && Objects.equals(this.parseMode, that.parseMode)
                && Objects.equals(this.captionEntities, that.captionEntities)
                && Objects.equals(this.showCaptionAboveMedia, that.showCaptionAboveMedia)
                && Objects.equals(this.disableNotification, that.disableNotification)
                && Objects.equals(this.protectContent, that.protectContent)
                && Objects.equals(this.allowPaidBroadcast, that.allowPaidBroadcast)
                && Objects.equals(this.messageEffectId, that.messageEffectId)
                && Objects.equals(this.replyParameters, that.replyParameters)
                && Objects.equals(this.replyMarkup, that.replyMarkup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.messageThreadId, this.widgetId, this.chatData, this.caption, this.parseMode, this.captionEntities, this.showCaptionAboveMedia, this.disableNotification, this.protectContent, this.allowPaidBroadcast, this.messageEffectId, this.replyParameters, this.replyMarkup);
    }

    @Override
    public String toString() {
        return "SendSharedWidget[chatId=" + this.chatId
                + ", messageThreadId=" + this.messageThreadId
                + ", widgetId=" + this.widgetId
                + ", chatData=" + this.chatData
                + ", caption=" + this.caption
                + ", parseMode=" + this.parseMode
                + ", captionEntities=" + this.captionEntities
                + ", showCaptionAboveMedia=" + this.showCaptionAboveMedia
                + ", disableNotification=" + this.disableNotification
                + ", protectContent=" + this.protectContent
                + ", allowPaidBroadcast=" + this.allowPaidBroadcast
                + ", messageEffectId=" + this.messageEffectId
                + ", replyParameters=" + this.replyParameters
                + ", replyMarkup=" + this.replyMarkup
                + "]";
    }
}
