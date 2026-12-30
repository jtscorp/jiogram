package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Chat;
import io.jiogram.types.User;
import io.jiogram.types.WidgetQueryType;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents an incoming query from a widget in a message sent by the bot or via the
 * bot. Use answerWidgetQuery to answer the query. Each user can send at most 5 queries per 5
 * seconds to the bot from all its widgets.
 *
 * @see <a href="https://core.telegram.org/bots/api#widgetquery">WidgetQuery in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class WidgetQuery {

    @JsonProperty("id")
    private final String id;

    @JsonProperty("from")
    private final User from;

    @JsonProperty("chat")
    private final @Nullable Chat chat;

    @JsonProperty("message_id")
    private final @Nullable Long messageId;

    @JsonProperty("inline_message_id")
    private final @Nullable String inlineMessageId;

    @JsonProperty("chat_instance")
    private final String chatInstance;

    @JsonProperty("chat_type")
    private final @Nullable String chatType;

    @JsonProperty("type")
    private final WidgetQueryType type;

    @JsonProperty("data")
    private final String data;

    @JsonProperty("widget_id")
    private final @Nullable String widgetId;

    /**
     * Creates a new {@code WidgetQuery} instance.
     *
     * @param id Unique identifier for this query
     * @param from Sender
     * @param chat Chat with the message containing the widget; omitted if the widget is in an
     *     inline message
     * @param messageId Identifier of the message containing the widget; omitted if the widget is in
     *     an inline message
     * @param inlineMessageId Identifier of the inline message containing the widget
     * @param chatInstance Global identifier, uniquely corresponding to the chat to which the
     *     message with the widget was sent
     * @param chatType For widgets in inline messages, type of the chat to which the message was
     *     sent. Can be either 'sender' for a private chat with the inline query sender, 'private',
     *     'group', 'supergroup', or 'channel'.
     * @param type Type of the query
     * @param data Data of the query, 1-64 bytes
     * @param widgetId Unique identifier of the shared widget, which sent the query; omitted if the
     *     widget isn't shared
     */
    @JsonCreator
    public WidgetQuery(
            @JsonProperty("id") String id,
            @JsonProperty("from") User from,
            @JsonProperty("chat") @Nullable Chat chat,
            @JsonProperty("message_id") @Nullable Long messageId,
            @JsonProperty("inline_message_id") @Nullable String inlineMessageId,
            @JsonProperty("chat_instance") String chatInstance,
            @JsonProperty("chat_type") @Nullable String chatType,
            @JsonProperty("type") WidgetQueryType type,
            @JsonProperty("data") String data,
            @JsonProperty("widget_id") @Nullable String widgetId) {
        this.id = id;
        this.from = from;
        this.chat = chat;
        this.messageId = messageId;
        this.inlineMessageId = inlineMessageId;
        this.chatInstance = chatInstance;
        this.chatType = chatType;
        this.type = type;
        this.data = data;
        this.widgetId = widgetId;
    }

    public static WidgetQuery of(String id, User from, String chatInstance, WidgetQueryType type, String data) {
        return new WidgetQuery(id, from, null, null, null, chatInstance, null, type, data, null);
    }

    /**
     * Unique identifier for this query
     */
    public String id() {
        return id;
    }

    /**
     * Sender
     */
    public User from() {
        return from;
    }

    /**
     * Chat with the message containing the widget; omitted if the widget is in an inline message
     */
    public @Nullable Chat chat() {
        return chat;
    }

    /**
     * Identifier of the message containing the widget; omitted if the widget is in an inline
     * message
     */
    public @Nullable Long messageId() {
        return messageId;
    }

    /**
     * Identifier of the inline message containing the widget
     */
    public @Nullable String inlineMessageId() {
        return inlineMessageId;
    }

    /**
     * Global identifier, uniquely corresponding to the chat to which the message with the widget
     * was sent
     */
    public String chatInstance() {
        return chatInstance;
    }

    /**
     * For widgets in inline messages, type of the chat to which the message was sent. Can be either
     * 'sender' for a private chat with the inline query sender, 'private', 'group', 'supergroup',
     * or 'channel'.
     */
    public @Nullable String chatType() {
        return chatType;
    }

    /**
     * Type of the query
     */
    public WidgetQueryType type() {
        return type;
    }

    /**
     * Data of the query, 1-64 bytes
     */
    public String data() {
        return data;
    }

    /**
     * Unique identifier of the shared widget, which sent the query; omitted if the widget isn't
     * shared
     */
    public @Nullable String widgetId() {
        return widgetId;
    }

    public WidgetQuery withId(String id) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withFrom(User from) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withChat(@Nullable Chat chat) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withMessageId(@Nullable Long messageId) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withInlineMessageId(@Nullable String inlineMessageId) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withChatInstance(String chatInstance) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withChatType(@Nullable String chatType) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withType(WidgetQueryType type) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withData(String data) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    public WidgetQuery withWidgetId(@Nullable String widgetId) {
        return new WidgetQuery(id, from, chat, messageId, inlineMessageId, chatInstance, chatType, type, data, widgetId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WidgetQuery)) {
            return false;
        }
        WidgetQuery that = (WidgetQuery) o;
        return Objects.equals(this.id, that.id)
                && Objects.equals(this.from, that.from)
                && Objects.equals(this.chat, that.chat)
                && Objects.equals(this.messageId, that.messageId)
                && Objects.equals(this.inlineMessageId, that.inlineMessageId)
                && Objects.equals(this.chatInstance, that.chatInstance)
                && Objects.equals(this.chatType, that.chatType)
                && Objects.equals(this.type, that.type)
                && Objects.equals(this.data, that.data)
                && Objects.equals(this.widgetId, that.widgetId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.from, this.chat, this.messageId, this.inlineMessageId, this.chatInstance, this.chatType, this.type, this.data, this.widgetId);
    }

    @Override
    public String toString() {
        return "WidgetQuery[id=" + this.id
                + ", from=" + this.from
                + ", chat=" + this.chat
                + ", messageId=" + this.messageId
                + ", inlineMessageId=" + this.inlineMessageId
                + ", chatInstance=" + this.chatInstance
                + ", chatType=" + this.chatType
                + ", type=" + this.type
                + ", data=" + this.data
                + ", widgetId=" + this.widgetId
                + "]";
    }
}
