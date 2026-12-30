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
 * Use this method to send animation files (GIF or H.264/MPEG-4 AVC video without sound). On
 * success, the sent Message is returned. Bots can currently send animation files of up to 50 MB in
 * size, this limit may be changed in the future.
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
 * @param animation Animation to send. Pass a file_id as String to send an animation that exists on
 *     the Telegram servers (recommended), pass an HTTP URL as a String for Telegram to get an
 *     animation from the Internet, or upload a new animation using multipart/form-data. More
 *     information on Sending Files
 * @param duration Duration of sent animation in seconds
 * @param width Animation width
 * @param height Animation height
 * @param thumbnail Thumbnail of the file sent; can be ignored if thumbnail generation for the file
 *     is supported server-side. The thumbnail should be in JPEG format and less than 200 kB in
 *     size. A thumbnail's width and height should not exceed 320. Ignored if the file is not
 *     uploaded using multipart/form-data. Thumbnails can't be reused and can be only uploaded as a
 *     new file, so you can pass 'attach://&lt;file_attach_name&gt;' if the thumbnail was uploaded
 *     using multipart/form-data under &lt;file_attach_name&gt;. More information on Sending Files
 * @param caption Animation caption (may also be used when resending animation by file_id), 0-1024
 *     characters after entities parsing
 * @param parseMode Mode for parsing entities in the animation caption. See formatting options for
 *     more details.
 * @param captionEntities A JSON-serialized list of special entities that appear in the caption,
 *     which can be specified instead of parse_mode
 * @param showCaptionAboveMedia Pass True if the caption must be shown above the message media
 * @param hasSpoiler Pass True if the animation needs to be covered with a spoiler animation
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
 * @see <a href="https://core.telegram.org/bots/api#sendanimation">sendAnimation in the Bot API</a>
 */
public record SendAnimation(
    @JsonProperty("business_connection_id") @Nullable String businessConnectionId,
    @JsonProperty("chat_id") @Nullable ChatId chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("direct_messages_topic_id") @Nullable Long directMessagesTopicId,
    @JsonProperty("ephemeral_message_parameters") @Nullable EphemeralMessageParameters ephemeralMessageParameters,
    @JsonProperty("animation") InputFileOrString animation,
    @JsonProperty("duration") @Nullable Long duration,
    @JsonProperty("width") @Nullable Long width,
    @JsonProperty("height") @Nullable Long height,
    @JsonProperty("thumbnail") @Nullable InputFileOrString thumbnail,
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
        return "sendAnimation";
    }

    @Override
    public String apiReturnType() {
        return "Message";
    }

    public static SendAnimation of(InputFileOrString animation) {
        return new SendAnimation(null, null, null, null, null, animation, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public static SendAnimation of(ChatId chatId, InputFileOrString animation) {
        return new SendAnimation(null, chatId, null, null, null, animation, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendAnimation answer(Message message, InputFileOrString animation) {
        return new SendAnimation(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, animation, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Like {@code answer}, as a reply to {@code message}.
     */
    public static SendAnimation reply(Message message, InputFileOrString animation) {
        return new SendAnimation(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, animation, null, null, null, null, null, null, null, null, null, null, null, null, null, null, ReplyTarget.replyTo(message), null);
    }

    public SendAnimation withBusinessConnectionId(@Nullable String businessConnectionId) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withChatId(@Nullable ChatId chatId) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withDirectMessagesTopicId(@Nullable Long directMessagesTopicId) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withEphemeralMessageParameters(@Nullable EphemeralMessageParameters ephemeralMessageParameters) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withAnimation(InputFileOrString animation) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withDuration(@Nullable Long duration) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withWidth(@Nullable Long width) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withHeight(@Nullable Long height) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withThumbnail(@Nullable InputFileOrString thumbnail) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withCaption(@Nullable String caption) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withParseMode(@Nullable ParseMode parseMode) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withCaptionEntities(@Nullable List<MessageEntity> captionEntities) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withShowCaptionAboveMedia(@Nullable Boolean showCaptionAboveMedia) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withHasSpoiler(@Nullable Boolean hasSpoiler) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withDisableNotification(@Nullable Boolean disableNotification) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withProtectContent(@Nullable Boolean protectContent) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withAllowPaidBroadcast(@Nullable Boolean allowPaidBroadcast) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withMessageEffectId(@Nullable String messageEffectId) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withSuggestedPostParameters(@Nullable SuggestedPostParameters suggestedPostParameters) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withReplyParameters(@Nullable ReplyParameters replyParameters) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendAnimation withReplyMarkup(@Nullable ReplyMarkup replyMarkup) {
        return new SendAnimation(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, animation, duration, width, height, thumbnail, caption, parseMode, captionEntities, showCaptionAboveMedia, hasSpoiler, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }
}
