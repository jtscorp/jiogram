package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.TelegramMethod;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit data of a widget in a message sent by the bot or via the bot (for inline
 * bots). Public data of a shared widget can be changed at most once per second. On success, True is
 * returned.
 *
 * @param chatId Required if inline_message_id is not specified. Unique identifier for the target
 *     chat or username of the target supergroup in the format &#64;username.
 * @param messageId Required if inline_message_id is not specified. Identifier of the message with
 *     the widget.
 * @param inlineMessageId Required if chat_id and message_id are not specified. Identifier of the
 *     inline message.
 * @param publicData New public data of the widget, 0-1024 bytes; pass an empty string to remove the
 *     public data. If omitted, then the public data isn't changed.
 * @param chatData New data of the widget, which is specific to the message, 0-1024 bytes; pass an
 *     empty string to remove the data. If omitted, then the data isn't changed.
 * @see <a href="https://core.telegram.org/bots/api#editmessagewidgetdata">editMessageWidgetData in the Bot API</a>
 */
public record EditMessageWidgetData(
    @JsonProperty("chat_id") @Nullable ChatId chatId,
    @JsonProperty("message_id") @Nullable Long messageId,
    @JsonProperty("inline_message_id") @Nullable String inlineMessageId,
    @JsonProperty("public_data") @Nullable String publicData,
    @JsonProperty("chat_data") @Nullable String chatData
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "editMessageWidgetData";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static EditMessageWidgetData of() {
        return new EditMessageWidgetData(null, null, null, null, null);
    }

    public EditMessageWidgetData withChatId(@Nullable ChatId chatId) {
        return new EditMessageWidgetData(chatId, messageId, inlineMessageId, publicData, chatData);
    }

    public EditMessageWidgetData withMessageId(@Nullable Long messageId) {
        return new EditMessageWidgetData(chatId, messageId, inlineMessageId, publicData, chatData);
    }

    public EditMessageWidgetData withInlineMessageId(@Nullable String inlineMessageId) {
        return new EditMessageWidgetData(chatId, messageId, inlineMessageId, publicData, chatData);
    }

    public EditMessageWidgetData withPublicData(@Nullable String publicData) {
        return new EditMessageWidgetData(chatId, messageId, inlineMessageId, publicData, chatData);
    }

    public EditMessageWidgetData withChatData(@Nullable String chatData) {
        return new EditMessageWidgetData(chatId, messageId, inlineMessageId, publicData, chatData);
    }
}
