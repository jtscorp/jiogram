package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.CopyTextButton;
import io.jiogram.types.DisabledButton;
import io.jiogram.types.LoginUrl;
import io.jiogram.types.RichText;
import io.jiogram.types.SwitchInlineQueryChosenChat;
import io.jiogram.types.WebAppInfo;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a button in a RichMessage. Exactly one of the fields other than text and
 * style must be used to specify the type of the button.
 *
 * @see <a href="https://core.telegram.org/bots/api#richmessagebutton">RichMessageButton in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichMessageButton {

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("style")
    private final @Nullable String style;

    @JsonProperty("url")
    private final @Nullable String url;

    @JsonProperty("callback_data")
    private final @Nullable String callbackData;

    @JsonProperty("web_app")
    private final @Nullable WebAppInfo webApp;

    @JsonProperty("login_url")
    private final @Nullable LoginUrl loginUrl;

    @JsonProperty("switch_inline_query")
    private final @Nullable String switchInlineQuery;

    @JsonProperty("switch_inline_query_current_chat")
    private final @Nullable String switchInlineQueryCurrentChat;

    @JsonProperty("switch_inline_query_chosen_chat")
    private final @Nullable SwitchInlineQueryChosenChat switchInlineQueryChosenChat;

    @JsonProperty("copy_text")
    private final @Nullable CopyTextButton copyText;

    @JsonProperty("disabled")
    private final @Nullable DisabledButton disabled;

    /**
     * Creates a new {@code RichMessageButton} instance.
     *
     * @param text Text of the button. May contain only plain text, RichTextCustomEmoji and
     *     RichTextDateTime entities.
     * @param style Style of the button. Must be one of 'danger', 'success', 'primary', or 'link'
     *     (the button is shown as a regular link without borders). Apps may use theme-specific
     *     colors for the button background and text based on the style. The style 'link' is allowed
     *     only for callback buttons.
     * @param url HTTP or tg:// URL to be opened when the button is pressed. Links
     *     tg://user?id=&lt;user_id&gt; can be used to mention a user by their identifier without
     *     using a username, if this is allowed by their privacy settings.
     * @param callbackData Data to be sent in a callback query to the bot when the button is
     *     pressed, 1-64 bytes
     * @param webApp Description of the Web App that will be launched when the user presses the
     *     button. The Web App will be able to send an arbitrary message on behalf of the user using
     *     the method answerWebAppQuery. Available only in private chats between a user and the bot.
     *     Not supported for messages sent on behalf of a business account.
     * @param loginUrl An HTTPS URL used to automatically authorize the user. Can be used as a
     *     replacement for the Telegram Login Widget. Not supported for ephemeral messages.
     * @param switchInlineQuery If set, pressing the button will prompt the user to select one of
     *     their chats, open that chat and insert the bot's username and the specified inline query
     *     in the input field. May be empty, in which case just the bot's username will be inserted.
     *     Not supported for messages sent in channel direct messages chats and on behalf of a
     *     business account.
     * @param switchInlineQueryCurrentChat If set, pressing the button will insert the bot's
     *     username and the specified inline query in the current chat's input field. May be empty,
     *     in which case only the bot's username will be inserted. Not supported in channels and for
     *     messages sent in channel direct messages chats and on behalf of a business account.
     * @param switchInlineQueryChosenChat If set, pressing the button will prompt the user to select
     *     one of their chats of the specified type, open that chat and insert the bot's username
     *     and the specified inline query in the input field. Not supported for messages sent in
     *     channel direct messages chats and on behalf of a business account.
     * @param copyText A button that copies the specified text to the clipboard
     * @param disabled If set, then the button is disabled and does nothing
     */
    @JsonCreator
    public RichMessageButton(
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
            @JsonProperty("disabled") @Nullable DisabledButton disabled) {
        this.text = text;
        this.style = style;
        this.url = url;
        this.callbackData = callbackData;
        this.webApp = webApp;
        this.loginUrl = loginUrl;
        this.switchInlineQuery = switchInlineQuery;
        this.switchInlineQueryCurrentChat = switchInlineQueryCurrentChat;
        this.switchInlineQueryChosenChat = switchInlineQueryChosenChat;
        this.copyText = copyText;
        this.disabled = disabled;
    }

    public static RichMessageButton of(RichText text) {
        return new RichMessageButton(text, null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Text of the button. May contain only plain text, RichTextCustomEmoji and RichTextDateTime
     * entities.
     */
    public RichText text() {
        return text;
    }

    /**
     * Style of the button. Must be one of 'danger', 'success', 'primary', or 'link' (the button is
     * shown as a regular link without borders). Apps may use theme-specific colors for the button
     * background and text based on the style. The style 'link' is allowed only for callback
     * buttons.
     */
    public @Nullable String style() {
        return style;
    }

    /**
     * HTTP or tg:// URL to be opened when the button is pressed. Links tg://user?id=&lt;user_id&gt;
     * can be used to mention a user by their identifier without using a username, if this is
     * allowed by their privacy settings.
     */
    public @Nullable String url() {
        return url;
    }

    /**
     * Data to be sent in a callback query to the bot when the button is pressed, 1-64 bytes
     */
    public @Nullable String callbackData() {
        return callbackData;
    }

    /**
     * Description of the Web App that will be launched when the user presses the button. The Web
     * App will be able to send an arbitrary message on behalf of the user using the method
     * answerWebAppQuery. Available only in private chats between a user and the bot. Not supported
     * for messages sent on behalf of a business account.
     */
    public @Nullable WebAppInfo webApp() {
        return webApp;
    }

    /**
     * An HTTPS URL used to automatically authorize the user. Can be used as a replacement for the
     * Telegram Login Widget. Not supported for ephemeral messages.
     */
    public @Nullable LoginUrl loginUrl() {
        return loginUrl;
    }

    /**
     * If set, pressing the button will prompt the user to select one of their chats, open that chat
     * and insert the bot's username and the specified inline query in the input field. May be
     * empty, in which case just the bot's username will be inserted. Not supported for messages
     * sent in channel direct messages chats and on behalf of a business account.
     */
    public @Nullable String switchInlineQuery() {
        return switchInlineQuery;
    }

    /**
     * If set, pressing the button will insert the bot's username and the specified inline query in
     * the current chat's input field. May be empty, in which case only the bot's username will be
     * inserted. Not supported in channels and for messages sent in channel direct messages chats
     * and on behalf of a business account.
     */
    public @Nullable String switchInlineQueryCurrentChat() {
        return switchInlineQueryCurrentChat;
    }

    /**
     * If set, pressing the button will prompt the user to select one of their chats of the
     * specified type, open that chat and insert the bot's username and the specified inline query
     * in the input field. Not supported for messages sent in channel direct messages chats and on
     * behalf of a business account.
     */
    public @Nullable SwitchInlineQueryChosenChat switchInlineQueryChosenChat() {
        return switchInlineQueryChosenChat;
    }

    /**
     * A button that copies the specified text to the clipboard
     */
    public @Nullable CopyTextButton copyText() {
        return copyText;
    }

    /**
     * If set, then the button is disabled and does nothing
     */
    public @Nullable DisabledButton disabled() {
        return disabled;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichMessageButton)) {
            return false;
        }
        RichMessageButton that = (RichMessageButton) o;
        return Objects.equals(this.text, that.text)
                && Objects.equals(this.style, that.style)
                && Objects.equals(this.url, that.url)
                && Objects.equals(this.callbackData, that.callbackData)
                && Objects.equals(this.webApp, that.webApp)
                && Objects.equals(this.loginUrl, that.loginUrl)
                && Objects.equals(this.switchInlineQuery, that.switchInlineQuery)
                && Objects.equals(this.switchInlineQueryCurrentChat, that.switchInlineQueryCurrentChat)
                && Objects.equals(this.switchInlineQueryChosenChat, that.switchInlineQueryChosenChat)
                && Objects.equals(this.copyText, that.copyText)
                && Objects.equals(this.disabled, that.disabled);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.style, this.url, this.callbackData, this.webApp, this.loginUrl, this.switchInlineQuery, this.switchInlineQueryCurrentChat, this.switchInlineQueryChosenChat, this.copyText, this.disabled);
    }

    @Override
    public String toString() {
        return "RichMessageButton[text=" + this.text
                + ", style=" + this.style
                + ", url=" + this.url
                + ", callbackData=" + this.callbackData
                + ", webApp=" + this.webApp
                + ", loginUrl=" + this.loginUrl
                + ", switchInlineQuery=" + this.switchInlineQuery
                + ", switchInlineQueryCurrentChat=" + this.switchInlineQueryCurrentChat
                + ", switchInlineQueryChosenChat=" + this.switchInlineQueryChosenChat
                + ", copyText=" + this.copyText
                + ", disabled=" + this.disabled
                + "]";
    }
}
