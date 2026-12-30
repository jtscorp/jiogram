package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.CopyTextButton;
import io.jiogram.types.DisabledButton;
import io.jiogram.types.LoginUrl;
import io.jiogram.types.RichText;
import io.jiogram.types.SwitchInlineQueryChosenChat;
import io.jiogram.types.WebAppInfo;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a button in a RichMessage. Exactly one of the fields other than text and
 * style must be used to specify the type of the button.
 *
 * @param text Text of the button. May contain only plain text, RichTextCustomEmoji and
 *     RichTextDateTime entities.
 * @param style Style of the button. Must be one of 'danger', 'success', 'primary', or 'link' (the
 *     button is shown as a regular link without borders). Apps may use theme-specific colors for
 *     the button background and text based on the style. The style 'link' is allowed only for
 *     callback buttons.
 * @param url HTTP or tg:// URL to be opened when the button is pressed. Links
 *     tg://user?id=&lt;user_id&gt; can be used to mention a user by their identifier without using
 *     a username, if this is allowed by their privacy settings.
 * @param callbackData Data to be sent in a callback query to the bot when the button is pressed,
 *     1-64 bytes
 * @param webApp Description of the Web App that will be launched when the user presses the button.
 *     The Web App will be able to send an arbitrary message on behalf of the user using the method
 *     answerWebAppQuery. Available only in private chats between a user and the bot. Not supported
 *     for messages sent on behalf of a business account.
 * @param loginUrl An HTTPS URL used to automatically authorize the user. Can be used as a
 *     replacement for the Telegram Login Widget. Not supported for ephemeral messages.
 * @param switchInlineQuery If set, pressing the button will prompt the user to select one of their
 *     chats, open that chat and insert the bot's username and the specified inline query in the
 *     input field. May be empty, in which case just the bot's username will be inserted. Not
 *     supported for messages sent in channel direct messages chats and on behalf of a business
 *     account.
 * @param switchInlineQueryCurrentChat If set, pressing the button will insert the bot's username
 *     and the specified inline query in the current chat's input field. May be empty, in which case
 *     only the bot's username will be inserted. Not supported in channels and for messages sent in
 *     channel direct messages chats and on behalf of a business account.
 * @param switchInlineQueryChosenChat If set, pressing the button will prompt the user to select one
 *     of their chats of the specified type, open that chat and insert the bot's username and the
 *     specified inline query in the input field. Not supported for messages sent in channel direct
 *     messages chats and on behalf of a business account.
 * @param copyText A button that copies the specified text to the clipboard
 * @param disabled If set, then the button is disabled and does nothing
 * @see <a href="https://core.telegram.org/bots/api#richmessagebutton">RichMessageButton in the Bot API</a>
 */
public record RichMessageButton(
    @JsonProperty("text") RichText text,
    @JsonProperty("style") @Nullable String style,
    @JsonProperty("url") @Nullable String url,
    @JsonProperty("callback_data") @Nullable String callbackData,
    @JsonProperty("web_app") @Nullable WebAppInfo webApp,
    @JsonProperty("login_url") @Nullable LoginUrl loginUrl,
    @JsonProperty("switch_inline_query") @Nullable String switchInlineQuery,
    @JsonProperty("switch_inline_query_current_chat") @Nullable String switchInlineQueryCurrentChat,
    @JsonProperty("switch_inline_query_chosen_chat") @Nullable SwitchInlineQueryChosenChat switchInlineQueryChosenChat,
    @JsonProperty("copy_text") @Nullable CopyTextButton copyText,
    @JsonProperty("disabled") @Nullable DisabledButton disabled
) {

    public static RichMessageButton of(RichText text) {
        return new RichMessageButton(text, null, null, null, null, null, null, null, null, null, null);
    }

    public RichMessageButton withText(RichText text) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withStyle(@Nullable String style) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withUrl(@Nullable String url) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withCallbackData(@Nullable String callbackData) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withWebApp(@Nullable WebAppInfo webApp) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withLoginUrl(@Nullable LoginUrl loginUrl) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withSwitchInlineQuery(@Nullable String switchInlineQuery) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withSwitchInlineQueryCurrentChat(@Nullable String switchInlineQueryCurrentChat) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withSwitchInlineQueryChosenChat(@Nullable SwitchInlineQueryChosenChat switchInlineQueryChosenChat) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withCopyText(@Nullable CopyTextButton copyText) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }

    public RichMessageButton withDisabled(@Nullable DisabledButton disabled) {
        return new RichMessageButton(text, style, url, callbackData, webApp, loginUrl, switchInlineQuery, switchInlineQueryCurrentChat, switchInlineQueryChosenChat, copyText, disabled);
    }
}
