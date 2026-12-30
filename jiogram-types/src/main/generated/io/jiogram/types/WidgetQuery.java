package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Chat;
import io.jiogram.types.User;
import io.jiogram.types.WidgetQueryType;
import org.jspecify.annotations.Nullable;

/**
 * This object represents an incoming query from a widget in a message sent by the bot or via the
 * bot. Use answerWidgetQuery to answer the query. Each user can send at most 5 queries per 5
 * seconds to the bot from all its widgets.
 *
 * @param id Unique identifier for this query
 * @param from Sender
 * @param chat Chat with the message containing the widget; omitted if the widget is in an inline
 *     message
 * @param messageId Identifier of the message containing the widget; omitted if the widget is in an
 *     inline message
 * @param inlineMessageId Identifier of the inline message containing the widget
 * @param chatInstance Global identifier, uniquely corresponding to the chat to which the message
 *     with the widget was sent
 * @param chatType For widgets in inline messages, type of the chat to which the message was sent.
 *     Can be either 'sender' for a private chat with the inline query sender, 'private', 'group',
 *     'supergroup', or 'channel'.
 * @param type Type of the query
 * @param data Data of the query, 1-64 bytes
 * @param widgetId Unique identifier of the shared widget, which sent the query; omitted if the
 *     widget isn't shared
 * @see <a href="https://core.telegram.org/bots/api#widgetquery">WidgetQuery in the Bot API</a>
 */
public record WidgetQuery(
    @JsonProperty("id") String id,
    @JsonProperty("from") User from,
    @JsonProperty("chat") @Nullable Chat chat,
    @JsonProperty("message_id") @Nullable Long messageId,
    @JsonProperty("inline_message_id") @Nullable String inlineMessageId,
    @JsonProperty("chat_instance") String chatInstance,
    @JsonProperty("chat_type") @Nullable String chatType,
    @JsonProperty("type") WidgetQueryType type,
    @JsonProperty("data") String data,
    @JsonProperty("widget_id") @Nullable String widgetId
) {

    public static WidgetQuery of(String id, User from, String chatInstance, WidgetQueryType type, String data) {
        return new WidgetQuery(id, from, null, null, null, chatInstance, null, type, data, null);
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
}
