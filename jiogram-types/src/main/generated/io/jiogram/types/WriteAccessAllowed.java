package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.User;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a service message about a user allowing a bot to write messages after
 * adding it to the attachment menu, launching a Web App from a link, or accepting an explicit
 * request from a Web App sent by the method requestWriteAccess, or about a user being invited to
 * the private chat with the bot by the owner of the bot.
 *
 * @param fromRequest True, if the access was granted after the user accepted an explicit request
 *     from a Web App sent by the method requestWriteAccess
 * @param webAppName Name of the Web App, if the access was granted when the Web App was launched
 *     from a link
 * @param fromAttachmentMenu True, if the access was granted when the bot was added to the
 *     attachment or side menu
 * @param inviter The owner of the bot, if the access was granted when the owner invited the user to
 *     the private chat with the bot. Bot owners can invite up to 10 users at once by pressing the
 *     link https://t.me/botinvite/&lt;bot_username&gt;.
 * @see <a href="https://core.telegram.org/bots/api#writeaccessallowed">WriteAccessAllowed in the Bot API</a>
 */
public record WriteAccessAllowed(
    @JsonProperty("from_request") @Nullable Boolean fromRequest,
    @JsonProperty("web_app_name") @Nullable String webAppName,
    @JsonProperty("from_attachment_menu") @Nullable Boolean fromAttachmentMenu,
    @JsonProperty("inviter") @Nullable User inviter
) {

    public static WriteAccessAllowed of() {
        return new WriteAccessAllowed(null, null, null, null);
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
}
