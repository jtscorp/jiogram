package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.User;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a service message about a user allowing a bot to write messages after
 * adding it to the attachment menu, launching a Web App from a link, or accepting an explicit
 * request from a Web App sent by the method requestWriteAccess, or about a user being invited to
 * the private chat with the bot by the owner of the bot.
 *
 * @see <a href="https://core.telegram.org/bots/api#writeaccessallowed">WriteAccessAllowed in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class WriteAccessAllowed {

    @JsonProperty("from_request")
    private final @Nullable Boolean fromRequest;

    @JsonProperty("web_app_name")
    private final @Nullable String webAppName;

    @JsonProperty("from_attachment_menu")
    private final @Nullable Boolean fromAttachmentMenu;

    @JsonProperty("inviter")
    private final @Nullable User inviter;

    /**
     * Creates a new {@code WriteAccessAllowed} instance.
     *
     * @param fromRequest True, if the access was granted after the user accepted an explicit
     *     request from a Web App sent by the method requestWriteAccess
     * @param webAppName Name of the Web App, if the access was granted when the Web App was
     *     launched from a link
     * @param fromAttachmentMenu True, if the access was granted when the bot was added to the
     *     attachment or side menu
     * @param inviter The owner of the bot, if the access was granted when the owner invited the
     *     user to the private chat with the bot. Bot owners can invite up to 10 users at once by
     *     pressing the link https://t.me/botinvite/&lt;bot_username&gt;.
     */
    @JsonCreator
    public WriteAccessAllowed(
            @JsonProperty("from_request") @Nullable Boolean fromRequest,
            @JsonProperty("web_app_name") @Nullable String webAppName,
            @JsonProperty("from_attachment_menu") @Nullable Boolean fromAttachmentMenu,
            @JsonProperty("inviter") @Nullable User inviter) {
        this.fromRequest = fromRequest;
        this.webAppName = webAppName;
        this.fromAttachmentMenu = fromAttachmentMenu;
        this.inviter = inviter;
    }

    public static WriteAccessAllowed of() {
        return new WriteAccessAllowed(null, null, null, null);
    }

    /**
     * True, if the access was granted after the user accepted an explicit request from a Web App
     * sent by the method requestWriteAccess
     */
    public @Nullable Boolean fromRequest() {
        return fromRequest;
    }

    /**
     * Name of the Web App, if the access was granted when the Web App was launched from a link
     */
    public @Nullable String webAppName() {
        return webAppName;
    }

    /**
     * True, if the access was granted when the bot was added to the attachment or side menu
     */
    public @Nullable Boolean fromAttachmentMenu() {
        return fromAttachmentMenu;
    }

    /**
     * The owner of the bot, if the access was granted when the owner invited the user to the
     * private chat with the bot. Bot owners can invite up to 10 users at once by pressing the link
     * https://t.me/botinvite/&lt;bot_username&gt;.
     */
    public @Nullable User inviter() {
        return inviter;
    }

    public WriteAccessAllowed withFromRequest(@Nullable Boolean fromRequest) {
        return new WriteAccessAllowed(fromRequest, webAppName, fromAttachmentMenu, inviter);
    }

    public WriteAccessAllowed withWebAppName(@Nullable String webAppName) {
        return new WriteAccessAllowed(fromRequest, webAppName, fromAttachmentMenu, inviter);
    }

    public WriteAccessAllowed withFromAttachmentMenu(@Nullable Boolean fromAttachmentMenu) {
        return new WriteAccessAllowed(fromRequest, webAppName, fromAttachmentMenu, inviter);
    }

    public WriteAccessAllowed withInviter(@Nullable User inviter) {
        return new WriteAccessAllowed(fromRequest, webAppName, fromAttachmentMenu, inviter);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WriteAccessAllowed)) {
            return false;
        }
        WriteAccessAllowed that = (WriteAccessAllowed) o;
        return Objects.equals(this.fromRequest, that.fromRequest)
                && Objects.equals(this.webAppName, that.webAppName)
                && Objects.equals(this.fromAttachmentMenu, that.fromAttachmentMenu)
                && Objects.equals(this.inviter, that.inviter);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.fromRequest, this.webAppName, this.fromAttachmentMenu, this.inviter);
    }

    @Override
    public String toString() {
        return "WriteAccessAllowed[fromRequest=" + this.fromRequest
                + ", webAppName=" + this.webAppName
                + ", fromAttachmentMenu=" + this.fromAttachmentMenu
                + ", inviter=" + this.inviter
                + "]";
    }
}
