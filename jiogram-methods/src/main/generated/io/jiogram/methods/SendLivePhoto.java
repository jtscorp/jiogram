package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.EphemeralMessageParameters;
import io.jiogram.types.InputFileOrString;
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
 * Use this method to send live photos. On success, the sent Message is returned.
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
 * @param livePhoto Live photo video to send. The video must be no longer than 10 seconds and must
 *     not exceed 10 MB in size. Pass a file_id as String to send a video that exists on the
 *     Telegram servers (recommended) or upload a new video using multipart/form-data. More
 *     information on Sending Files. Sending live photos by a URL is currently unsupported.
 * @param photo The static photo to send. Pass a file_id as String to send a photo that exists on
 *     the Telegram servers (recommended) or upload a new video using multipart/form-data. More
 *     information on Sending Files. Sending live photos by a URL is currently unsupported.
 * @param caption Video caption (may also be used when resending videos by file_id), 0-1024
 *     characters after entities parsing
 * @param parseMode Mode for parsing entities in the video caption. See formatting options for more
 *     details.
 * @param captionEntities A JSON-serialized list of special entities that appear in the caption,
 *     which can be specified instead of parse_mode
 * @param showCaptionAboveMedia Pass True if the caption must be shown above the message media
 * @param hasSpoiler Pass True if the video needs to be covered with a spoiler animation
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
 * @see <a href="https://core.telegram.org/bots/api#sendlivephoto">sendLivePhoto in the Bot API</a>
 */
public record SendLivePhoto(
    @JsonProperty("business_connection_id") @Nullable String businessConnectionId,
    @JsonProperty("chat_id") @Nullable ChatId chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("direct_messages_topic_id") @Nullable Long directMessagesTopicId,
    @JsonProperty("ephemeral_message_parameters") @Nullable EphemeralMessageParameters ephemeralMessageParameters,
    @JsonProperty("live_photo") InputFileOrString livePhoto,
    @JsonProperty("photo") InputFileOrString photo,
    @JsonProperty("caption") @Nullable String caption,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("caption_entities") @Nullable List<MessageEntity> captionEntities,
    @JsonProperty("show_caption_above_media") @Nullable Boolean showCaptionAboveMedia,
    @JsonProperty("has_spoiler") @Nullable Boolean hasSpoiler,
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
        return "sendLivePhoto";
    }

    @Override
    public String apiReturnType() {
        return "Message";
    }

    public static SendLivePhoto of(InputFileOrString livePhoto, InputFileOrString photo) {
        return new SendLivePhoto(null, null, null, null, null, livePhoto, photo, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public static SendLivePhoto of(ChatId chatId, InputFileOrString livePhoto, InputFileOrString photo) {
        return new SendLivePhoto(null, chatId, null, null, null, livePhoto, photo, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendLivePhoto answer(Message message, InputFileOrString livePhoto, InputFileOrString photo) {
        return new SendLivePhoto(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, livePhoto, photo, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Like {@code answer}, as a reply to {@code message}.
     */
    public static SendLivePhoto reply(Message message, InputFileOrString livePhoto, InputFileOrString photo) {
        return new SendLivePhoto(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, livePhoto, photo, null, null, null, null, null, null, null, null, null, null, ReplyTarget.replyTo(message), null);
    }

    public SendLivePhoto withBusinessConnectionId(@Nullable String businessConnectionId) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withChatId(@Nullable ChatId chatId) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withDirectMessagesTopicId(@Nullable Long directMessagesTopicId) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withEphemeralMessageParameters(@Nullable EphemeralMessageParameters ephemeralMessageParameters) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withLivePhoto(InputFileOrString livePhoto) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withPhoto(InputFileOrString photo) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withCaption(@Nullable String caption) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withParseMode(@Nullable ParseMode parseMode) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withHasSpoiler(@Nullable Boolean hasSpoiler) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withDisableNotification(@Nullable Boolean disableNotification) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withProtectContent(@Nullable Boolean protectContent) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withAllowPaidBroadcast(@Nullable Boolean allowPaidBroadcast) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withMessageEffectId(@Nullable String messageEffectId) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withSuggestedPostParameters(@Nullable SuggestedPostParameters suggestedPostParameters) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withReplyParameters(@Nullable ReplyParameters replyParameters) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendLivePhoto withReplyMarkup(@Nullable ReplyMarkup replyMarkup) {
        return new SendLivePhoto(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, livePhoto, photo, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }
}
