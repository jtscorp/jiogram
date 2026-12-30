package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to change settings of the bot. Settings that aren't specified remain unchanged.
 * Returns True on success.
 *
 * @param supportsInlineQueries Pass True to enable inline mode for the bot or False to disable it
 * @param inlineQueryPlaceholder New placeholder for inline queries, which is shown in the input
 *     field after the bot's username. Pass an empty string to use the default placeholder.
 * @param needsInlineQueryLocation Pass True to request the location of the user with every inline
 *     query to the bot or False to stop requesting it
 * @param inlineFeedbackShareDenominator Denominator of the share of chosen inline results received
 *     by the bot; the bot receives 1 out of inline_feedback_share_denominator chosen results. Must
 *     be one of 1, 10, 100, or 1000. Pass 0 to stop receiving chosen inline results.
 * @param canJoinGroups Pass True to allow adding the bot to groups or False to disallow it
 * @param canReadAllGroupMessages Pass True to disable privacy mode for the bot or False to enable
 *     it
 * @param canConnectToBusiness Pass True to allow connecting the bot to user accounts to manage them
 *     or False to disallow it
 * @param canManageBots Pass True to allow creating other bots that will be controlled by the bot or
 *     False to disallow it
 * @param supportsGuestQueries Pass True to allow guest queries to the bot from chats it isn't a
 *     member of or False to disallow them
 * @param supportsJoinRequestQueries Pass True to allow assigning the bot to process join request
 *     queries or False to disallow it
 * @param hasTopicsEnabled Pass True to enable forum topic mode in private chats with the bot or
 *     False to disable it
 * @param allowsUsersToCreateTopics Pass True to allow users to create and delete topics in private
 *     chats with the bot or False to disallow it
 * @param hasTopicSidebar Pass True to show topics in private chats with the bot in a sidebar or
 *     False to stop showing them in a sidebar
 * @param canCommunicateWithBots Pass True to allow the bot to communicate with other bots in
 *     groups, private chats, and through business accounts or False to disallow it
 * @param callbackQueryMode Mode in which the bot receives callback queries from buttons in messages
 *     sent by the bot. Must be one of 'default' (the field message is always used and contains an
 *     InaccessibleMessage if the message is inaccessible to the bot), 'auto' (the field
 *     inline_message_id is used instead of the field message if the message is inaccessible to the
 *     bot; the field message can still contain an inaccessible message if the message has just been
 *     deleted), or 'inline' (the field inline_message_id is always used instead of the field
 *     message).
 * @see <a href="https://core.telegram.org/bots/api#setmysettings">setMySettings in the Bot API</a>
 */
public record SetMySettings(
    @JsonProperty("supports_inline_queries") @Nullable Boolean supportsInlineQueries,
    @JsonProperty("inline_query_placeholder") @Nullable String inlineQueryPlaceholder,
    @JsonProperty("needs_inline_query_location") @Nullable Boolean needsInlineQueryLocation,
    @JsonProperty("inline_feedback_share_denominator") @Nullable Long inlineFeedbackShareDenominator,
    @JsonProperty("can_join_groups") @Nullable Boolean canJoinGroups,
    @JsonProperty("can_read_all_group_messages") @Nullable Boolean canReadAllGroupMessages,
    @JsonProperty("can_connect_to_business") @Nullable Boolean canConnectToBusiness,
    @JsonProperty("can_manage_bots") @Nullable Boolean canManageBots,
    @JsonProperty("supports_guest_queries") @Nullable Boolean supportsGuestQueries,
    @JsonProperty("supports_join_request_queries") @Nullable Boolean supportsJoinRequestQueries,
    @JsonProperty("has_topics_enabled") @Nullable Boolean hasTopicsEnabled,
    @JsonProperty("allows_users_to_create_topics") @Nullable Boolean allowsUsersToCreateTopics,
    @JsonProperty("has_topic_sidebar") @Nullable Boolean hasTopicSidebar,
    @JsonProperty("can_communicate_with_bots") @Nullable Boolean canCommunicateWithBots,
    @JsonProperty("callback_query_mode") @Nullable String callbackQueryMode
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "setMySettings";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static SetMySettings of() {
        return new SetMySettings(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public SetMySettings withSupportsInlineQueries(@Nullable Boolean supportsInlineQueries) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withInlineQueryPlaceholder(@Nullable String inlineQueryPlaceholder) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withNeedsInlineQueryLocation(@Nullable Boolean needsInlineQueryLocation) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withInlineFeedbackShareDenominator(@Nullable Long inlineFeedbackShareDenominator) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withCanJoinGroups(@Nullable Boolean canJoinGroups) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withCanReadAllGroupMessages(@Nullable Boolean canReadAllGroupMessages) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withCanConnectToBusiness(@Nullable Boolean canConnectToBusiness) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withCanManageBots(@Nullable Boolean canManageBots) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withSupportsGuestQueries(@Nullable Boolean supportsGuestQueries) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withSupportsJoinRequestQueries(@Nullable Boolean supportsJoinRequestQueries) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withHasTopicsEnabled(@Nullable Boolean hasTopicsEnabled) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withAllowsUsersToCreateTopics(@Nullable Boolean allowsUsersToCreateTopics) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withHasTopicSidebar(@Nullable Boolean hasTopicSidebar) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withCanCommunicateWithBots(@Nullable Boolean canCommunicateWithBots) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }

    public SetMySettings withCallbackQueryMode(@Nullable String callbackQueryMode) {
        return new SetMySettings(supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, inlineFeedbackShareDenominator, canJoinGroups, canReadAllGroupMessages, canConnectToBusiness, canManageBots, supportsGuestQueries, supportsJoinRequestQueries, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canCommunicateWithBots, callbackQueryMode);
    }
}
