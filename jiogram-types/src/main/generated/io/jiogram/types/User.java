package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a Telegram user or bot.
 *
 * @param id Unique identifier for this user or bot. This number may have more than 32 significant
 *     bits and some programming languages may have difficulty/silent defects in interpreting it.
 *     But it has at most 52 significant bits, so a 64-bit integer or double-precision float type
 *     are safe for storing this identifier.
 * @param isBot True, if this user is a bot
 * @param firstName User's or bot's first name
 * @param lastName User's or bot's last name
 * @param username User's or bot's username
 * @param languageCode IETF language tag of the user's language
 * @param isPremium True, if this user is a Telegram Premium user
 * @param addedToAttachmentMenu True, if this user added the bot to the attachment menu
 * @see <a href="https://core.telegram.org/bots/api#user">User in the Bot API</a>
 */
public record User(
    @JsonProperty("id") long id,
    @JsonProperty("is_bot") boolean isBot,
    @JsonProperty("first_name") String firstName,
    @JsonProperty("last_name") @Nullable String lastName,
    @JsonProperty("username") @Nullable String username,
    @JsonProperty("language_code") @Nullable String languageCode,
    @JsonProperty("is_premium") @Nullable Boolean isPremium,
    @JsonProperty("added_to_attachment_menu") @Nullable Boolean addedToAttachmentMenu
) {

    public static User of(long id, boolean isBot, String firstName) {
        return new User(id, isBot, firstName, null, null, null, null, null);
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
}
