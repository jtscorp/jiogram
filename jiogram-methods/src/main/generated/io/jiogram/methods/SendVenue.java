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
 * Use this method to send information about a venue. On success, the sent Message is returned.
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
 * @param latitude Latitude of the venue
 * @param longitude Longitude of the venue
 * @param title Name of the venue
 * @param address Address of the venue
 * @param foursquareId Foursquare identifier of the venue
 * @param foursquareType Foursquare type of the venue, if known. (For example,
 *     'arts_entertainment/default', 'arts_entertainment/aquarium' or 'food/icecream'.)
 * @param googlePlaceId Google Places identifier of the venue
 * @param googlePlaceType Google Places type of the venue. (See supported types.)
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
 * @see <a href="https://core.telegram.org/bots/api#sendvenue">sendVenue in the Bot API</a>
 */
public record SendVenue(
    @JsonProperty("business_connection_id") @Nullable String businessConnectionId,
    @JsonProperty("chat_id") @Nullable ChatId chatId,
    @JsonProperty("message_thread_id") @Nullable Long messageThreadId,
    @JsonProperty("direct_messages_topic_id") @Nullable Long directMessagesTopicId,
    @JsonProperty("ephemeral_message_parameters") @Nullable EphemeralMessageParameters ephemeralMessageParameters,
    @JsonProperty("latitude") double latitude,
    @JsonProperty("longitude") double longitude,
    @JsonProperty("title") String title,
    @JsonProperty("address") String address,
    @JsonProperty("foursquare_id") @Nullable String foursquareId,
    @JsonProperty("foursquare_type") @Nullable String foursquareType,
    @JsonProperty("google_place_id") @Nullable String googlePlaceId,
    @JsonProperty("google_place_type") @Nullable String googlePlaceType,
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
        return "sendVenue";
    }

    @Override
    public String apiReturnType() {
        return "Message";
    }

    public static SendVenue of(double latitude, double longitude, String title, String address) {
        return new SendVenue(null, null, null, null, null, latitude, longitude, title, address, null, null, null, null, null, null, null, null, null, null, null);
    }

    public static SendVenue of(ChatId chatId, double latitude, double longitude, String title, String address) {
        return new SendVenue(null, chatId, null, null, null, latitude, longitude, title, address, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Sends to the chat of {@code message}, and to its forum topic, business connection or direct
     * messages topic when it came from one.
     */
    public static SendVenue answer(Message message, double latitude, double longitude, String title, String address) {
        return new SendVenue(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, latitude, longitude, title, address, null, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Like {@code answer}, as a reply to {@code message}.
     */
    public static SendVenue reply(Message message, double latitude, double longitude, String title, String address) {
        return new SendVenue(ReplyTarget.businessConnectionId(message), ReplyTarget.chatId(message), ReplyTarget.messageThreadId(message), ReplyTarget.directMessagesTopicId(message), null, latitude, longitude, title, address, null, null, null, null, null, null, null, null, null, ReplyTarget.replyTo(message), null);
    }

    public SendVenue withBusinessConnectionId(@Nullable String businessConnectionId) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withChatId(@Nullable ChatId chatId) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withMessageThreadId(@Nullable Long messageThreadId) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withDirectMessagesTopicId(@Nullable Long directMessagesTopicId) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withEphemeralMessageParameters(@Nullable EphemeralMessageParameters ephemeralMessageParameters) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withLatitude(double latitude) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withLongitude(double longitude) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withTitle(String title) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withAddress(String address) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withFoursquareId(@Nullable String foursquareId) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withFoursquareType(@Nullable String foursquareType) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withGooglePlaceId(@Nullable String googlePlaceId) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withGooglePlaceType(@Nullable String googlePlaceType) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withDisableNotification(@Nullable Boolean disableNotification) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withProtectContent(@Nullable Boolean protectContent) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withAllowPaidBroadcast(@Nullable Boolean allowPaidBroadcast) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withMessageEffectId(@Nullable String messageEffectId) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withSuggestedPostParameters(@Nullable SuggestedPostParameters suggestedPostParameters) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withReplyParameters(@Nullable ReplyParameters replyParameters) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }

    public SendVenue withReplyMarkup(@Nullable ReplyMarkup replyMarkup) {
        return new SendVenue(businessConnectionId, chatId, messageThreadId, directMessagesTopicId, ephemeralMessageParameters, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType, disableNotification, protectContent, allowPaidBroadcast, messageEffectId, suggestedPostParameters, replyParameters, replyMarkup);
    }
}
