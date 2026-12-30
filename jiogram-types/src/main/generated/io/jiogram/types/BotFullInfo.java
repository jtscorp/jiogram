package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object contains full information about the bot itself.
 *
 * @param id Unique identifier for this bot. This number may have more than 32 significant bits and
 *     some programming languages may have difficulty/silent defects in interpreting it. But it has
 *     at most 52 significant bits, so a 64-bit integer or double-precision float type are safe for
 *     storing this identifier.
 * @param isBot Always True
 * @param firstName Bot's first name
 * @param username Bot's username
 * @param activeUsernames If non-empty, the list of all active usernames of the bot
 * @param canJoinGroups True, if the bot can be added to groups
 * @param canReadAllGroupMessages True, if privacy mode is disabled for the bot
 * @param supportsGuestQueries True, if the bot supports guest queries from chats it is not a member
 *     of
 * @param supportsInlineQueries True, if the bot supports inline queries
 * @param inlineQueryPlaceholder Placeholder for inline queries, which is shown in the input field
 *     after the bot's username; omitted if the default placeholder is used
 * @param needsInlineQueryLocation True, if the bot requests the location of the user with every
 *     inline query
 * @param canConnectToBusiness True, if the bot can be connected to a user account to manage it
 * @param hasMainWebApp True, if the bot has a main Web App
 * @param hasTopicsEnabled True, if the bot has forum topic mode enabled in private chats
 * @param allowsUsersToCreateTopics True, if the bot allows users to create and delete topics in
 *     private chats
 * @param hasTopicSidebar True, if topics in private chats with the bot are shown in a sidebar
 * @param canManageBots True, if other bots can be created to be controlled by the bot
 * @param supportsJoinRequestQueries True, if the bot supports join request queries and can be
 *     assigned to process them
 * @see <a href="https://core.telegram.org/bots/api#botfullinfo">BotFullInfo in the Bot API</a>
 */
public record BotFullInfo(
    @JsonProperty("id") long id,
    @JsonProperty("is_bot") boolean isBot,
    @JsonProperty("first_name") String firstName,
    @JsonProperty("username") @Nullable String username,
    @JsonProperty("active_usernames") @Nullable List<String> activeUsernames,
    @JsonProperty("can_join_groups") boolean canJoinGroups,
    @JsonProperty("can_read_all_group_messages") boolean canReadAllGroupMessages,
    @JsonProperty("supports_guest_queries") boolean supportsGuestQueries,
    @JsonProperty("supports_inline_queries") boolean supportsInlineQueries,
    @JsonProperty("inline_query_placeholder") @Nullable String inlineQueryPlaceholder,
    @JsonProperty("needs_inline_query_location") boolean needsInlineQueryLocation,
    @JsonProperty("can_connect_to_business") boolean canConnectToBusiness,
    @JsonProperty("has_main_web_app") boolean hasMainWebApp,
    @JsonProperty("has_topics_enabled") boolean hasTopicsEnabled,
    @JsonProperty("allows_users_to_create_topics") boolean allowsUsersToCreateTopics,
    @JsonProperty("has_topic_sidebar") boolean hasTopicSidebar,
    @JsonProperty("can_manage_bots") boolean canManageBots,
    @JsonProperty("supports_join_request_queries") boolean supportsJoinRequestQueries
) {

    public static BotFullInfo of(long id, boolean isBot, String firstName, boolean canJoinGroups, boolean canReadAllGroupMessages, boolean supportsGuestQueries, boolean supportsInlineQueries, boolean needsInlineQueryLocation, boolean canConnectToBusiness, boolean hasMainWebApp, boolean hasTopicsEnabled, boolean allowsUsersToCreateTopics, boolean hasTopicSidebar, boolean canManageBots, boolean supportsJoinRequestQueries) {
        return new BotFullInfo(id, isBot, firstName, null, null, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, null, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withId(long id) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withIsBot(boolean isBot) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withFirstName(String firstName) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withUsername(@Nullable String username) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withActiveUsernames(@Nullable List<String> activeUsernames) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withCanJoinGroups(boolean canJoinGroups) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withCanReadAllGroupMessages(boolean canReadAllGroupMessages) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withSupportsGuestQueries(boolean supportsGuestQueries) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withSupportsInlineQueries(boolean supportsInlineQueries) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withInlineQueryPlaceholder(@Nullable String inlineQueryPlaceholder) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withNeedsInlineQueryLocation(boolean needsInlineQueryLocation) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withCanConnectToBusiness(boolean canConnectToBusiness) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withHasMainWebApp(boolean hasMainWebApp) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withHasTopicsEnabled(boolean hasTopicsEnabled) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withAllowsUsersToCreateTopics(boolean allowsUsersToCreateTopics) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withHasTopicSidebar(boolean hasTopicSidebar) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withCanManageBots(boolean canManageBots) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    public BotFullInfo withSupportsJoinRequestQueries(boolean supportsJoinRequestQueries) {
        return new BotFullInfo(id, isBot, firstName, username, activeUsernames, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, inlineQueryPlaceholder, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }
}
