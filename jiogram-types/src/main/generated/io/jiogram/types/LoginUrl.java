package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a parameter of the inline keyboard button used to automatically authorize
 * a user. It serves as a great replacement for the Telegram Login Widget when the user is coming
 * from Telegram. All the user needs to do is tap/click a button and confirm that they want to log
 * in:
 * <br>Sample bot: &#64;DiscussBot
 *
 * @see <a href="https://core.telegram.org/bots/api#loginurl">LoginUrl in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class LoginUrl {

    @JsonProperty("url")
    private final String url;

    @JsonProperty("forward_text")
    private final @Nullable String forwardText;

    @JsonProperty("bot_username")
    private final @Nullable String botUsername;

    @JsonProperty("request_write_access")
    private final @Nullable Boolean requestWriteAccess;

    /**
     * Creates a new {@code LoginUrl} instance.
     *
     * @param url An HTTPS URL to be opened with user authorization data added to the query string
     *     when the button is pressed. If the user refuses to provide authorization data, the
     *     original URL without information about the user will be opened. The data added is the
     *     same as described in Receiving authorization data. NOTE: You must always check the hash
     *     of the received data to verify the authentication and the integrity of the data as
     *     described in Checking authorization.
     * @param forwardText New text of the button in forwarded messages
     * @param botUsername Username of a bot, which will be used for user authorization; not
     *     supported in RichMessageButton. See Setting up a bot for more details. If not specified,
     *     the current bot's username will be assumed. The url's domain must be the same as the
     *     domain linked with the bot. See Linking your domain to the bot for more details.
     * @param requestWriteAccess Pass True to request the permission for your bot to send messages
     *     to the user
     */
    @JsonCreator
    public LoginUrl(
            @JsonProperty("url") String url,
            @JsonProperty("forward_text") @Nullable String forwardText,
            @JsonProperty("bot_username") @Nullable String botUsername,
            @JsonProperty("request_write_access") @Nullable Boolean requestWriteAccess) {
        this.url = url;
        this.forwardText = forwardText;
        this.botUsername = botUsername;
        this.requestWriteAccess = requestWriteAccess;
    }

    public static LoginUrl of(String url) {
        return new LoginUrl(url, null, null, null);
    }

    /**
     * An HTTPS URL to be opened with user authorization data added to the query string when the
     * button is pressed. If the user refuses to provide authorization data, the original URL
     * without information about the user will be opened. The data added is the same as described in
     * Receiving authorization data. NOTE: You must always check the hash of the received data to
     * verify the authentication and the integrity of the data as described in Checking
     * authorization.
     */
    public String url() {
        return url;
    }

    /**
     * New text of the button in forwarded messages
     */
    public @Nullable String forwardText() {
        return forwardText;
    }

    /**
     * Username of a bot, which will be used for user authorization; not supported in
     * RichMessageButton. See Setting up a bot for more details. If not specified, the current bot's
     * username will be assumed. The url's domain must be the same as the domain linked with the
     * bot. See Linking your domain to the bot for more details.
     */
    public @Nullable String botUsername() {
        return botUsername;
    }

    /**
     * Pass True to request the permission for your bot to send messages to the user
     */
    public @Nullable Boolean requestWriteAccess() {
        return requestWriteAccess;
    }

    public LoginUrl withUrl(String url) {
        return new LoginUrl(url, forwardText, botUsername, requestWriteAccess);
    }

    public LoginUrl withForwardText(@Nullable String forwardText) {
        return new LoginUrl(url, forwardText, botUsername, requestWriteAccess);
    }

    public LoginUrl withBotUsername(@Nullable String botUsername) {
        return new LoginUrl(url, forwardText, botUsername, requestWriteAccess);
    }

    public LoginUrl withRequestWriteAccess(@Nullable Boolean requestWriteAccess) {
        return new LoginUrl(url, forwardText, botUsername, requestWriteAccess);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LoginUrl)) {
            return false;
        }
        LoginUrl that = (LoginUrl) o;
        return Objects.equals(this.url, that.url)
                && Objects.equals(this.forwardText, that.forwardText)
                && Objects.equals(this.botUsername, that.botUsername)
                && Objects.equals(this.requestWriteAccess, that.requestWriteAccess);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.url, this.forwardText, this.botUsername, this.requestWriteAccess);
    }

    @Override
    public String toString() {
        return "LoginUrl[url=" + this.url
                + ", forwardText=" + this.forwardText
                + ", botUsername=" + this.botUsername
                + ", requestWriteAccess=" + this.requestWriteAccess
                + "]";
    }
}
