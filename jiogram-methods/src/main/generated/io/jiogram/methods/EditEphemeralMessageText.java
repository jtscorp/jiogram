package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.InlineKeyboardMarkup;
import io.jiogram.types.InputRichMessage;
import io.jiogram.types.LinkPreviewOptions;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.TelegramMethod;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Use this method to edit an ephemeral text or rich message. Note that it is not guaranteed that
 * the user will receive the message edit event, especially if they are offline. On success, True is
 * returned.
 *
 * @param chatId Unique identifier for the target chat or username of the target supergroup in the
 *     format &#64;username
 * @param receiverUserId Identifier of the user who received the message
 * @param ephemeralMessageId Identifier of the ephemeral message to edit
 * @param text New text of the message, 1-4096 characters after entity parsing; required if
 *     rich_message isn't specified
 * @param parseMode Mode for parsing entities in the message text. See formatting options for more
 *     details.
 * @param entities A JSON-serialized list of special entities that appear in message text, which can
 *     be specified instead of parse_mode
 * @param richMessage New rich content of the message; required if text isn't specified
 * @param linkPreviewOptions Link preview generation options for the message
 * @param replyMarkup A JSON-serialized object for an inline keyboard
 * @see <a href="https://core.telegram.org/bots/api#editephemeralmessagetext">editEphemeralMessageText in the Bot API</a>
 */
public record EditEphemeralMessageText(
    @JsonProperty("chat_id") ChatId chatId,
    @JsonProperty("receiver_user_id") long receiverUserId,
    @JsonProperty("ephemeral_message_id") long ephemeralMessageId,
    @JsonProperty("text") @Nullable String text,
    @JsonProperty("parse_mode") @Nullable ParseMode parseMode,
    @JsonProperty("entities") @Nullable List<MessageEntity> entities,
    @JsonProperty("rich_message") @Nullable InputRichMessage richMessage,
    @JsonProperty("link_preview_options") @Nullable LinkPreviewOptions linkPreviewOptions,
    @JsonProperty("reply_markup") @Nullable InlineKeyboardMarkup replyMarkup
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "editEphemeralMessageText";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public static EditEphemeralMessageText of(ChatId chatId, long receiverUserId, long ephemeralMessageId) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, null, null, null, null, null, null);
    }

    public EditEphemeralMessageText withChatId(ChatId chatId) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withReceiverUserId(long receiverUserId) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withEphemeralMessageId(long ephemeralMessageId) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withText(@Nullable String text) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withParseMode(@Nullable ParseMode parseMode) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withEntities(@Nullable List<MessageEntity> entities) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withRichMessage(@Nullable InputRichMessage richMessage) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withLinkPreviewOptions(@Nullable LinkPreviewOptions linkPreviewOptions) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }

    public EditEphemeralMessageText withReplyMarkup(@Nullable InlineKeyboardMarkup replyMarkup) {
        return new EditEphemeralMessageText(chatId, receiverUserId, ephemeralMessageId, text, parseMode, entities, richMessage, linkPreviewOptions, replyMarkup);
    }
}
