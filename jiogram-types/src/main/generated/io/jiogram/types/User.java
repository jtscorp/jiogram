package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a Telegram user or bot.
 *
 * @see <a href="https://core.telegram.org/bots/api#user">User in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class User {

    @JsonProperty("id")
    private final long id;

    @JsonProperty("is_bot")
    private final boolean isBot;

    @JsonProperty("first_name")
    private final String firstName;

    @JsonProperty("last_name")
    private final @Nullable String lastName;

    @JsonProperty("username")
    private final @Nullable String username;

    @JsonProperty("language_code")
    private final @Nullable String languageCode;

    @JsonProperty("is_premium")
    private final @Nullable Boolean isPremium;

    @JsonProperty("added_to_attachment_menu")
    private final @Nullable Boolean addedToAttachmentMenu;

    /**
     * Creates a new {@code User} instance.
     *
     * @param id Unique identifier for this user or bot. This number may have more than 32
     *     significant bits and some programming languages may have difficulty/silent defects in
     *     interpreting it. But it has at most 52 significant bits, so a 64-bit integer or
     *     double-precision float type are safe for storing this identifier.
     * @param isBot True, if this user is a bot
     * @param firstName User's or bot's first name
     * @param lastName User's or bot's last name
     * @param username User's or bot's username
     * @param languageCode IETF language tag of the user's language
     * @param isPremium True, if this user is a Telegram Premium user
     * @param addedToAttachmentMenu True, if this user added the bot to the attachment menu
     */
    @JsonCreator
    public User(
            @JsonProperty("id") long id,
            @JsonProperty("is_bot") boolean isBot,
            @JsonProperty("first_name") String firstName,
            @JsonProperty("last_name") @Nullable String lastName,
            @JsonProperty("username") @Nullable String username,
            @JsonProperty("language_code") @Nullable String languageCode,
            @JsonProperty("is_premium") @Nullable Boolean isPremium,
            @JsonProperty("added_to_attachment_menu") @Nullable Boolean addedToAttachmentMenu) {
        this.id = id;
        this.isBot = isBot;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.languageCode = languageCode;
        this.isPremium = isPremium;
        this.addedToAttachmentMenu = addedToAttachmentMenu;
    }

    public static User of(long id, boolean isBot, String firstName) {
        return new User(id, isBot, firstName, null, null, null, null, null);
    }

    /**
     * Unique identifier for this user or bot. This number may have more than 32 significant bits
     * and some programming languages may have difficulty/silent defects in interpreting it. But it
     * has at most 52 significant bits, so a 64-bit integer or double-precision float type are safe
     * for storing this identifier.
     */
    public long id() {
        return id;
    }

    /**
     * True, if this user is a bot
     */
    public boolean isBot() {
        return isBot;
    }

    /**
     * User's or bot's first name
     */
    public String firstName() {
        return firstName;
    }

    /**
     * User's or bot's last name
     */
    public @Nullable String lastName() {
        return lastName;
    }

    /**
     * User's or bot's username
     */
    public @Nullable String username() {
        return username;
    }

    /**
     * IETF language tag of the user's language
     */
    public @Nullable String languageCode() {
        return languageCode;
    }

    /**
     * True, if this user is a Telegram Premium user
     */
    public @Nullable Boolean isPremium() {
        return isPremium;
    }

    /**
     * True, if this user added the bot to the attachment menu
     */
    public @Nullable Boolean addedToAttachmentMenu() {
        return addedToAttachmentMenu;
    }

    public User withId(long id) {
        return new User(id, isBot, firstName, lastName, username, languageCode, isPremium, addedToAttachmentMenu);
    }

    public User withIsBot(boolean isBot) {
        return new User(id, isBot, firstName, lastName, username, languageCode, isPremium, addedToAttachmentMenu);
    }

    public User withFirstName(String firstName) {
        return new User(id, isBot, firstName, lastName, username, languageCode, isPremium, addedToAttachmentMenu);
    }

    public User withLastName(@Nullable String lastName) {
        return new User(id, isBot, firstName, lastName, username, languageCode, isPremium, addedToAttachmentMenu);
    }

    public User withUsername(@Nullable String username) {
        return new User(id, isBot, firstName, lastName, username, languageCode, isPremium, addedToAttachmentMenu);
    }

    public User withLanguageCode(@Nullable String languageCode) {
        return new User(id, isBot, firstName, lastName, username, languageCode, isPremium, addedToAttachmentMenu);
    }

    public User withIsPremium(@Nullable Boolean isPremium) {
        return new User(id, isBot, firstName, lastName, username, languageCode, isPremium, addedToAttachmentMenu);
    }

    public User withAddedToAttachmentMenu(@Nullable Boolean addedToAttachmentMenu) {
        return new User(id, isBot, firstName, lastName, username, languageCode, isPremium, addedToAttachmentMenu);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof User)) {
            return false;
        }
        User that = (User) o;
        return this.id == that.id
                && this.isBot == that.isBot
                && Objects.equals(this.firstName, that.firstName)
                && Objects.equals(this.lastName, that.lastName)
                && Objects.equals(this.username, that.username)
                && Objects.equals(this.languageCode, that.languageCode)
                && Objects.equals(this.isPremium, that.isPremium)
                && Objects.equals(this.addedToAttachmentMenu, that.addedToAttachmentMenu);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.isBot, this.firstName, this.lastName, this.username, this.languageCode, this.isPremium, this.addedToAttachmentMenu);
    }

    @Override
    public String toString() {
        return "User[id=" + this.id
                + ", isBot=" + this.isBot
                + ", firstName=" + this.firstName
                + ", lastName=" + this.lastName
                + ", username=" + this.username
                + ", languageCode=" + this.languageCode
                + ", isPremium=" + this.isPremium
                + ", addedToAttachmentMenu=" + this.addedToAttachmentMenu
                + "]";
    }
}
