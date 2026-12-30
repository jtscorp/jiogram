package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit data of a widget in a message sent by the bot or via the bot (for inline
 * bots). Public data of a shared widget can be changed at most once per second. On success, True is
 * returned.
 *
 * @see <a href="https://core.telegram.org/bots/api#editmessagewidgetdata">editMessageWidgetData in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class EditMessageWidgetData implements TelegramMethod<Boolean> {

    @JsonProperty("chat_id")
    private final @Nullable ChatId chatId;

    @JsonProperty("message_id")
    private final @Nullable Long messageId;

    @JsonProperty("inline_message_id")
    private final @Nullable String inlineMessageId;

    @JsonProperty("public_data")
    private final @Nullable String publicData;

    @JsonProperty("chat_data")
    private final @Nullable String chatData;

    /**
     * Creates a new {@code EditMessageWidgetData} instance.
     *
     * @param chatId Required if inline_message_id is not specified. Unique identifier for the
     *     target chat or username of the target supergroup in the format &#64;username.
     * @param messageId Required if inline_message_id is not specified. Identifier of the message
     *     with the widget.
     * @param inlineMessageId Required if chat_id and message_id are not specified. Identifier of
     *     the inline message.
     * @param publicData New public data of the widget, 0-1024 bytes; pass an empty string to remove
     *     the public data. If omitted, then the public data isn't changed.
     * @param chatData New data of the widget, which is specific to the message, 0-1024 bytes; pass
     *     an empty string to remove the data. If omitted, then the data isn't changed.
     */
    @JsonCreator
    public EditMessageWidgetData(
            @JsonProperty("chat_id") @Nullable ChatId chatId,
            @JsonProperty("message_id") @Nullable Long messageId,
            @JsonProperty("inline_message_id") @Nullable String inlineMessageId,
            @JsonProperty("public_data") @Nullable String publicData,
            @JsonProperty("chat_data") @Nullable String chatData) {
        this.chatId = chatId;
        this.messageId = messageId;
        this.inlineMessageId = inlineMessageId;
        this.publicData = publicData;
        this.chatData = chatData;
    }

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

    /**
     * Required if inline_message_id is not specified. Unique identifier for the target chat or
     * username of the target supergroup in the format &#64;username.
     */
    public @Nullable ChatId chatId() {
        return chatId;
    }

    /**
     * Required if inline_message_id is not specified. Identifier of the message with the widget.
     */
    public @Nullable Long messageId() {
        return messageId;
    }

    /**
     * Required if chat_id and message_id are not specified. Identifier of the inline message.
     */
    public @Nullable String inlineMessageId() {
        return inlineMessageId;
    }

    /**
     * New public data of the widget, 0-1024 bytes; pass an empty string to remove the public data.
     * If omitted, then the public data isn't changed.
     */
    public @Nullable String publicData() {
        return publicData;
    }

    /**
     * New data of the widget, which is specific to the message, 0-1024 bytes; pass an empty string
     * to remove the data. If omitted, then the data isn't changed.
     */
    public @Nullable String chatData() {
        return chatData;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EditMessageWidgetData)) {
            return false;
        }
        EditMessageWidgetData that = (EditMessageWidgetData) o;
        return Objects.equals(this.chatId, that.chatId)
                && Objects.equals(this.messageId, that.messageId)
                && Objects.equals(this.inlineMessageId, that.inlineMessageId)
                && Objects.equals(this.publicData, that.publicData)
                && Objects.equals(this.chatData, that.chatData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatId, this.messageId, this.inlineMessageId, this.publicData, this.chatData);
    }

    @Override
    public String toString() {
        return "EditMessageWidgetData[chatId=" + this.chatId
                + ", messageId=" + this.messageId
                + ", inlineMessageId=" + this.inlineMessageId
                + ", publicData=" + this.publicData
                + ", chatData=" + this.chatData
                + "]";
    }
}
