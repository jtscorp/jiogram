package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to change settings of the bot. Settings that aren't specified remain unchanged.
 * Returns True on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#setmysettings">setMySettings in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SetMySettings implements TelegramMethod<Boolean> {

    @JsonProperty("supports_inline_queries")
    private final @Nullable Boolean supportsInlineQueries;

    @JsonProperty("inline_query_placeholder")
    private final @Nullable String inlineQueryPlaceholder;

    @JsonProperty("needs_inline_query_location")
    private final @Nullable Boolean needsInlineQueryLocation;

    @JsonProperty("inline_feedback_share_denominator")
    private final @Nullable Long inlineFeedbackShareDenominator;

    @JsonProperty("can_join_groups")
    private final @Nullable Boolean canJoinGroups;

    @JsonProperty("can_read_all_group_messages")
    private final @Nullable Boolean canReadAllGroupMessages;

    @JsonProperty("can_connect_to_business")
    private final @Nullable Boolean canConnectToBusiness;

    @JsonProperty("can_manage_bots")
    private final @Nullable Boolean canManageBots;

    @JsonProperty("supports_guest_queries")
    private final @Nullable Boolean supportsGuestQueries;

    @JsonProperty("supports_join_request_queries")
    private final @Nullable Boolean supportsJoinRequestQueries;

    @JsonProperty("has_topics_enabled")
    private final @Nullable Boolean hasTopicsEnabled;

    @JsonProperty("allows_users_to_create_topics")
    private final @Nullable Boolean allowsUsersToCreateTopics;

    @JsonProperty("has_topic_sidebar")
    private final @Nullable Boolean hasTopicSidebar;

    @JsonProperty("can_communicate_with_bots")
    private final @Nullable Boolean canCommunicateWithBots;

    @JsonProperty("callback_query_mode")
    private final @Nullable String callbackQueryMode;

    /**
     * Creates a new {@code SetMySettings} instance.
     *
     * @param supportsInlineQueries Pass True to enable inline mode for the bot or False to disable
     *     it
     * @param inlineQueryPlaceholder New placeholder for inline queries, which is shown in the input
     *     field after the bot's username. Pass an empty string to use the default placeholder.
     * @param needsInlineQueryLocation Pass True to request the location of the user with every
     *     inline query to the bot or False to stop requesting it
     * @param inlineFeedbackShareDenominator Denominator of the share of chosen inline results
     *     received by the bot; the bot receives 1 out of inline_feedback_share_denominator chosen
     *     results. Must be one of 1, 10, 100, or 1000. Pass 0 to stop receiving chosen inline
     *     results.
     * @param canJoinGroups Pass True to allow adding the bot to groups or False to disallow it
     * @param canReadAllGroupMessages Pass True to disable privacy mode for the bot or False to
     *     enable it
     * @param canConnectToBusiness Pass True to allow connecting the bot to user accounts to manage
     *     them or False to disallow it
     * @param canManageBots Pass True to allow creating other bots that will be controlled by the
     *     bot or False to disallow it
     * @param supportsGuestQueries Pass True to allow guest queries to the bot from chats it isn't a
     *     member of or False to disallow them
     * @param supportsJoinRequestQueries Pass True to allow assigning the bot to process join
     *     request queries or False to disallow it
     * @param hasTopicsEnabled Pass True to enable forum topic mode in private chats with the bot or
     *     False to disable it
     * @param allowsUsersToCreateTopics Pass True to allow users to create and delete topics in
     *     private chats with the bot or False to disallow it
     * @param hasTopicSidebar Pass True to show topics in private chats with the bot in a sidebar or
     *     False to stop showing them in a sidebar
     * @param canCommunicateWithBots Pass True to allow the bot to communicate with other bots in
     *     groups, private chats, and through business accounts or False to disallow it
     * @param callbackQueryMode Mode in which the bot receives callback queries from buttons in
     *     messages sent by the bot. Must be one of 'default' (the field message is always used and
     *     contains an InaccessibleMessage if the message is inaccessible to the bot), 'auto' (the
     *     field inline_message_id is used instead of the field message if the message is
     *     inaccessible to the bot; the field message can still contain an inaccessible message if
     *     the message has just been deleted), or 'inline' (the field inline_message_id is always
     *     used instead of the field message).
     */
    @JsonCreator
    public SetMySettings(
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
            @JsonProperty("callback_query_mode") @Nullable String callbackQueryMode) {
        this.supportsInlineQueries = supportsInlineQueries;
        this.inlineQueryPlaceholder = inlineQueryPlaceholder;
        this.needsInlineQueryLocation = needsInlineQueryLocation;
        this.inlineFeedbackShareDenominator = inlineFeedbackShareDenominator;
        this.canJoinGroups = canJoinGroups;
        this.canReadAllGroupMessages = canReadAllGroupMessages;
        this.canConnectToBusiness = canConnectToBusiness;
        this.canManageBots = canManageBots;
        this.supportsGuestQueries = supportsGuestQueries;
        this.supportsJoinRequestQueries = supportsJoinRequestQueries;
        this.hasTopicsEnabled = hasTopicsEnabled;
        this.allowsUsersToCreateTopics = allowsUsersToCreateTopics;
        this.hasTopicSidebar = hasTopicSidebar;
        this.canCommunicateWithBots = canCommunicateWithBots;
        this.callbackQueryMode = callbackQueryMode;
    }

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

    /**
     * Pass True to enable inline mode for the bot or False to disable it
     */
    public @Nullable Boolean supportsInlineQueries() {
        return supportsInlineQueries;
    }

    /**
     * New placeholder for inline queries, which is shown in the input field after the bot's
     * username. Pass an empty string to use the default placeholder.
     */
    public @Nullable String inlineQueryPlaceholder() {
        return inlineQueryPlaceholder;
    }

    /**
     * Pass True to request the location of the user with every inline query to the bot or False to
     * stop requesting it
     */
    public @Nullable Boolean needsInlineQueryLocation() {
        return needsInlineQueryLocation;
    }

    /**
     * Denominator of the share of chosen inline results received by the bot; the bot receives 1 out
     * of inline_feedback_share_denominator chosen results. Must be one of 1, 10, 100, or 1000. Pass
     * 0 to stop receiving chosen inline results.
     */
    public @Nullable Long inlineFeedbackShareDenominator() {
        return inlineFeedbackShareDenominator;
    }

    /**
     * Pass True to allow adding the bot to groups or False to disallow it
     */
    public @Nullable Boolean canJoinGroups() {
        return canJoinGroups;
    }

    /**
     * Pass True to disable privacy mode for the bot or False to enable it
     */
    public @Nullable Boolean canReadAllGroupMessages() {
        return canReadAllGroupMessages;
    }

    /**
     * Pass True to allow connecting the bot to user accounts to manage them or False to disallow it
     */
    public @Nullable Boolean canConnectToBusiness() {
        return canConnectToBusiness;
    }

    /**
     * Pass True to allow creating other bots that will be controlled by the bot or False to
     * disallow it
     */
    public @Nullable Boolean canManageBots() {
        return canManageBots;
    }

    /**
     * Pass True to allow guest queries to the bot from chats it isn't a member of or False to
     * disallow them
     */
    public @Nullable Boolean supportsGuestQueries() {
        return supportsGuestQueries;
    }

    /**
     * Pass True to allow assigning the bot to process join request queries or False to disallow it
     */
    public @Nullable Boolean supportsJoinRequestQueries() {
        return supportsJoinRequestQueries;
    }

    /**
     * Pass True to enable forum topic mode in private chats with the bot or False to disable it
     */
    public @Nullable Boolean hasTopicsEnabled() {
        return hasTopicsEnabled;
    }

    /**
     * Pass True to allow users to create and delete topics in private chats with the bot or False
     * to disallow it
     */
    public @Nullable Boolean allowsUsersToCreateTopics() {
        return allowsUsersToCreateTopics;
    }

    /**
     * Pass True to show topics in private chats with the bot in a sidebar or False to stop showing
     * them in a sidebar
     */
    public @Nullable Boolean hasTopicSidebar() {
        return hasTopicSidebar;
    }

    /**
     * Pass True to allow the bot to communicate with other bots in groups, private chats, and
     * through business accounts or False to disallow it
     */
    public @Nullable Boolean canCommunicateWithBots() {
        return canCommunicateWithBots;
    }

    /**
     * Mode in which the bot receives callback queries from buttons in messages sent by the bot.
     * Must be one of 'default' (the field message is always used and contains an
     * InaccessibleMessage if the message is inaccessible to the bot), 'auto' (the field
     * inline_message_id is used instead of the field message if the message is inaccessible to the
     * bot; the field message can still contain an inaccessible message if the message has just been
     * deleted), or 'inline' (the field inline_message_id is always used instead of the field
     * message).
     */
    public @Nullable String callbackQueryMode() {
        return callbackQueryMode;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SetMySettings)) {
            return false;
        }
        SetMySettings that = (SetMySettings) o;
        return Objects.equals(this.supportsInlineQueries, that.supportsInlineQueries)
                && Objects.equals(this.inlineQueryPlaceholder, that.inlineQueryPlaceholder)
                && Objects.equals(this.needsInlineQueryLocation, that.needsInlineQueryLocation)
                && Objects.equals(this.inlineFeedbackShareDenominator, that.inlineFeedbackShareDenominator)
                && Objects.equals(this.canJoinGroups, that.canJoinGroups)
                && Objects.equals(this.canReadAllGroupMessages, that.canReadAllGroupMessages)
                && Objects.equals(this.canConnectToBusiness, that.canConnectToBusiness)
                && Objects.equals(this.canManageBots, that.canManageBots)
                && Objects.equals(this.supportsGuestQueries, that.supportsGuestQueries)
                && Objects.equals(this.supportsJoinRequestQueries, that.supportsJoinRequestQueries)
                && Objects.equals(this.hasTopicsEnabled, that.hasTopicsEnabled)
                && Objects.equals(this.allowsUsersToCreateTopics, that.allowsUsersToCreateTopics)
                && Objects.equals(this.hasTopicSidebar, that.hasTopicSidebar)
                && Objects.equals(this.canCommunicateWithBots, that.canCommunicateWithBots)
                && Objects.equals(this.callbackQueryMode, that.callbackQueryMode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.supportsInlineQueries, this.inlineQueryPlaceholder, this.needsInlineQueryLocation, this.inlineFeedbackShareDenominator, this.canJoinGroups, this.canReadAllGroupMessages, this.canConnectToBusiness, this.canManageBots, this.supportsGuestQueries, this.supportsJoinRequestQueries, this.hasTopicsEnabled, this.allowsUsersToCreateTopics, this.hasTopicSidebar, this.canCommunicateWithBots, this.callbackQueryMode);
    }

    @Override
    public String toString() {
        return "SetMySettings[supportsInlineQueries=" + this.supportsInlineQueries
                + ", inlineQueryPlaceholder=" + this.inlineQueryPlaceholder
                + ", needsInlineQueryLocation=" + this.needsInlineQueryLocation
                + ", inlineFeedbackShareDenominator=" + this.inlineFeedbackShareDenominator
                + ", canJoinGroups=" + this.canJoinGroups
                + ", canReadAllGroupMessages=" + this.canReadAllGroupMessages
                + ", canConnectToBusiness=" + this.canConnectToBusiness
                + ", canManageBots=" + this.canManageBots
                + ", supportsGuestQueries=" + this.supportsGuestQueries
                + ", supportsJoinRequestQueries=" + this.supportsJoinRequestQueries
                + ", hasTopicsEnabled=" + this.hasTopicsEnabled
                + ", allowsUsersToCreateTopics=" + this.allowsUsersToCreateTopics
                + ", hasTopicSidebar=" + this.hasTopicSidebar
                + ", canCommunicateWithBots=" + this.canCommunicateWithBots
                + ", callbackQueryMode=" + this.callbackQueryMode
                + "]";
    }
}
