package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object contains full information about the bot itself.
 *
 * @see <a href="https://core.telegram.org/bots/api#botfullinfo">BotFullInfo in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class BotFullInfo {

    @JsonProperty("id")
    private final long id;

    @JsonProperty("is_bot")
    private final boolean isBot;

    @JsonProperty("first_name")
    private final String firstName;

    @JsonProperty("username")
    private final @Nullable String username;

    @JsonProperty("active_usernames")
    private final @Nullable List<String> activeUsernames;

    @JsonProperty("can_join_groups")
    private final boolean canJoinGroups;

    @JsonProperty("can_read_all_group_messages")
    private final boolean canReadAllGroupMessages;

    @JsonProperty("supports_guest_queries")
    private final boolean supportsGuestQueries;

    @JsonProperty("supports_inline_queries")
    private final boolean supportsInlineQueries;

    @JsonProperty("inline_query_placeholder")
    private final @Nullable String inlineQueryPlaceholder;

    @JsonProperty("needs_inline_query_location")
    private final boolean needsInlineQueryLocation;

    @JsonProperty("can_connect_to_business")
    private final boolean canConnectToBusiness;

    @JsonProperty("has_main_web_app")
    private final boolean hasMainWebApp;

    @JsonProperty("has_topics_enabled")
    private final boolean hasTopicsEnabled;

    @JsonProperty("allows_users_to_create_topics")
    private final boolean allowsUsersToCreateTopics;

    @JsonProperty("has_topic_sidebar")
    private final boolean hasTopicSidebar;

    @JsonProperty("can_manage_bots")
    private final boolean canManageBots;

    @JsonProperty("supports_join_request_queries")
    private final boolean supportsJoinRequestQueries;

    /**
     * Creates a new {@code BotFullInfo} instance.
     *
     * @param id Unique identifier for this bot. This number may have more than 32 significant bits
     *     and some programming languages may have difficulty/silent defects in interpreting it. But
     *     it has at most 52 significant bits, so a 64-bit integer or double-precision float type
     *     are safe for storing this identifier.
     * @param isBot Always True
     * @param firstName Bot's first name
     * @param username Bot's username
     * @param activeUsernames If non-empty, the list of all active usernames of the bot
     * @param canJoinGroups True, if the bot can be added to groups
     * @param canReadAllGroupMessages True, if privacy mode is disabled for the bot
     * @param supportsGuestQueries True, if the bot supports guest queries from chats it is not a
     *     member of
     * @param supportsInlineQueries True, if the bot supports inline queries
     * @param inlineQueryPlaceholder Placeholder for inline queries, which is shown in the input
     *     field after the bot's username; omitted if the default placeholder is used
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
     */
    @JsonCreator
    public BotFullInfo(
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
            @JsonProperty("supports_join_request_queries") boolean supportsJoinRequestQueries) {
        this.id = id;
        this.isBot = isBot;
        this.firstName = firstName;
        this.username = username;
        this.activeUsernames = activeUsernames;
        this.canJoinGroups = canJoinGroups;
        this.canReadAllGroupMessages = canReadAllGroupMessages;
        this.supportsGuestQueries = supportsGuestQueries;
        this.supportsInlineQueries = supportsInlineQueries;
        this.inlineQueryPlaceholder = inlineQueryPlaceholder;
        this.needsInlineQueryLocation = needsInlineQueryLocation;
        this.canConnectToBusiness = canConnectToBusiness;
        this.hasMainWebApp = hasMainWebApp;
        this.hasTopicsEnabled = hasTopicsEnabled;
        this.allowsUsersToCreateTopics = allowsUsersToCreateTopics;
        this.hasTopicSidebar = hasTopicSidebar;
        this.canManageBots = canManageBots;
        this.supportsJoinRequestQueries = supportsJoinRequestQueries;
    }

    public static BotFullInfo of(long id, boolean isBot, String firstName, boolean canJoinGroups, boolean canReadAllGroupMessages, boolean supportsGuestQueries, boolean supportsInlineQueries, boolean needsInlineQueryLocation, boolean canConnectToBusiness, boolean hasMainWebApp, boolean hasTopicsEnabled, boolean allowsUsersToCreateTopics, boolean hasTopicSidebar, boolean canManageBots, boolean supportsJoinRequestQueries) {
        return new BotFullInfo(id, isBot, firstName, null, null, canJoinGroups, canReadAllGroupMessages, supportsGuestQueries, supportsInlineQueries, null, needsInlineQueryLocation, canConnectToBusiness, hasMainWebApp, hasTopicsEnabled, allowsUsersToCreateTopics, hasTopicSidebar, canManageBots, supportsJoinRequestQueries);
    }

    /**
     * Unique identifier for this bot. This number may have more than 32 significant bits and some
     * programming languages may have difficulty/silent defects in interpreting it. But it has at
     * most 52 significant bits, so a 64-bit integer or double-precision float type are safe for
     * storing this identifier.
     */
    public long id() {
        return id;
    }

    /**
     * Always True
     */
    public boolean isBot() {
        return isBot;
    }

    /**
     * Bot's first name
     */
    public String firstName() {
        return firstName;
    }

    /**
     * Bot's username
     */
    public @Nullable String username() {
        return username;
    }

    /**
     * If non-empty, the list of all active usernames of the bot
     */
    public @Nullable List<String> activeUsernames() {
        return activeUsernames;
    }

    /**
     * True, if the bot can be added to groups
     */
    public boolean canJoinGroups() {
        return canJoinGroups;
    }

    /**
     * True, if privacy mode is disabled for the bot
     */
    public boolean canReadAllGroupMessages() {
        return canReadAllGroupMessages;
    }

    /**
     * True, if the bot supports guest queries from chats it is not a member of
     */
    public boolean supportsGuestQueries() {
        return supportsGuestQueries;
    }

    /**
     * True, if the bot supports inline queries
     */
    public boolean supportsInlineQueries() {
        return supportsInlineQueries;
    }

    /**
     * Placeholder for inline queries, which is shown in the input field after the bot's username;
     * omitted if the default placeholder is used
     */
    public @Nullable String inlineQueryPlaceholder() {
        return inlineQueryPlaceholder;
    }

    /**
     * True, if the bot requests the location of the user with every inline query
     */
    public boolean needsInlineQueryLocation() {
        return needsInlineQueryLocation;
    }

    /**
     * True, if the bot can be connected to a user account to manage it
     */
    public boolean canConnectToBusiness() {
        return canConnectToBusiness;
    }

    /**
     * True, if the bot has a main Web App
     */
    public boolean hasMainWebApp() {
        return hasMainWebApp;
    }

    /**
     * True, if the bot has forum topic mode enabled in private chats
     */
    public boolean hasTopicsEnabled() {
        return hasTopicsEnabled;
    }

    /**
     * True, if the bot allows users to create and delete topics in private chats
     */
    public boolean allowsUsersToCreateTopics() {
        return allowsUsersToCreateTopics;
    }

    /**
     * True, if topics in private chats with the bot are shown in a sidebar
     */
    public boolean hasTopicSidebar() {
        return hasTopicSidebar;
    }

    /**
     * True, if other bots can be created to be controlled by the bot
     */
    public boolean canManageBots() {
        return canManageBots;
    }

    /**
     * True, if the bot supports join request queries and can be assigned to process them
     */
    public boolean supportsJoinRequestQueries() {
        return supportsJoinRequestQueries;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BotFullInfo)) {
            return false;
        }
        BotFullInfo that = (BotFullInfo) o;
        return this.id == that.id
                && this.isBot == that.isBot
                && Objects.equals(this.firstName, that.firstName)
                && Objects.equals(this.username, that.username)
                && Objects.equals(this.activeUsernames, that.activeUsernames)
                && this.canJoinGroups == that.canJoinGroups
                && this.canReadAllGroupMessages == that.canReadAllGroupMessages
                && this.supportsGuestQueries == that.supportsGuestQueries
                && this.supportsInlineQueries == that.supportsInlineQueries
                && Objects.equals(this.inlineQueryPlaceholder, that.inlineQueryPlaceholder)
                && this.needsInlineQueryLocation == that.needsInlineQueryLocation
                && this.canConnectToBusiness == that.canConnectToBusiness
                && this.hasMainWebApp == that.hasMainWebApp
                && this.hasTopicsEnabled == that.hasTopicsEnabled
                && this.allowsUsersToCreateTopics == that.allowsUsersToCreateTopics
                && this.hasTopicSidebar == that.hasTopicSidebar
                && this.canManageBots == that.canManageBots
                && this.supportsJoinRequestQueries == that.supportsJoinRequestQueries;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.isBot, this.firstName, this.username, this.activeUsernames, this.canJoinGroups, this.canReadAllGroupMessages, this.supportsGuestQueries, this.supportsInlineQueries, this.inlineQueryPlaceholder, this.needsInlineQueryLocation, this.canConnectToBusiness, this.hasMainWebApp, this.hasTopicsEnabled, this.allowsUsersToCreateTopics, this.hasTopicSidebar, this.canManageBots, this.supportsJoinRequestQueries);
    }

    @Override
    public String toString() {
        return "BotFullInfo[id=" + this.id
                + ", isBot=" + this.isBot
                + ", firstName=" + this.firstName
                + ", username=" + this.username
                + ", activeUsernames=" + this.activeUsernames
                + ", canJoinGroups=" + this.canJoinGroups
                + ", canReadAllGroupMessages=" + this.canReadAllGroupMessages
                + ", supportsGuestQueries=" + this.supportsGuestQueries
                + ", supportsInlineQueries=" + this.supportsInlineQueries
                + ", inlineQueryPlaceholder=" + this.inlineQueryPlaceholder
                + ", needsInlineQueryLocation=" + this.needsInlineQueryLocation
                + ", canConnectToBusiness=" + this.canConnectToBusiness
                + ", hasMainWebApp=" + this.hasMainWebApp
                + ", hasTopicsEnabled=" + this.hasTopicsEnabled
                + ", allowsUsersToCreateTopics=" + this.allowsUsersToCreateTopics
                + ", hasTopicSidebar=" + this.hasTopicSidebar
                + ", canManageBots=" + this.canManageBots
                + ", supportsJoinRequestQueries=" + this.supportsJoinRequestQueries
                + "]";
    }
}
