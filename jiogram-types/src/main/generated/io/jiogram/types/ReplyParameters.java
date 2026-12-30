package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.ChatId;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Describes reply parameters for the message that is being sent.
 *
 * @param messageId Identifier of the message that will be replied to in the current chat, or in the
 *     chat chat_id if it is specified. Required if ephemeral_message_id isn't specified.
 * @param chatId If the message to be replied to is from a different chat, unique identifier for the
 *     chat or username of the bot, supergroup, or channel in the format &#64;username. Not
 *     supported for messages sent on behalf of a business account, messages from channel direct
 *     messages chats and ephemeral messages.
 * @param ephemeralMessageId Identifier of the incoming ephemeral message that will be replied to in
 *     the current chat. A reply to an ephemeral message must itself be an ephemeral message. An
 *     ephemeral message may only be replied to within 15 seconds of being sent. Required if
 *     message_id isn't specified.
 * @param allowSendingWithoutReply Pass True if the message should be sent even if the specified
 *     message to be replied to is not found. Always False for replies in another chat or forum
 *     topic, and sent ephemeral messages. Always True for messages sent on behalf of a business
 *     account.
 * @param quote Quoted part of the message to be replied to; 0-1024 characters after entities
 *     parsing. The quote must be an exact substring of the message to be replied to, including
 *     bold, italic, underline, strikethrough, spoiler, custom_emoji, and date_time entities. The
 *     message will fail to send if the quote isn't found in the original message. Ignored for
 *     ephemeral messages.
 * @param quoteParseMode Mode for parsing entities in the quote. See formatting options for more
 *     details.
 * @param quoteEntities A JSON-serialized list of special entities that appear in the quote. It can
 *     be specified instead of quote_parse_mode.
 * @param quoteRichTexts A JSON-serialized list of quoted parts of the rich message to be replied
 *     to. Must contain one element for each quoted text of the message in the order of their
 *     appearance. Each of the following is a separate quoted text: the text of a paragraph, a
 *     heading, a preformatted block, a footer, or a mathematical expression; the text and the
 *     credit of a block quotation or a pull quotation; the summary of a details block; the caption
 *     and each cell of a table; the text and the credit of a caption of a media block, a collage, a
 *     slideshow, or a map. Texts of blocks nested in lists, block quotations, details, collages,
 *     and slideshows are separate quoted texts too. The first and the last elements can contain
 *     only a part of the corresponding text; all other elements must contain the whole text.
 *     Formatting of the quoted parts must be kept, and rich texts must be nested in the same way as
 *     in the message received from the server. Mathematical expressions must be quoted entirely.
 *     Buttons in RichBlockButtons, anchors and dividers can't be quoted. Up to 32 quoted texts with
 *     total length up to 1024 characters can be specified. Only plain text, RichTextBold,
 *     RichTextItalic, RichTextUnderline, RichTextStrikethrough, RichTextSpoiler, RichTextSubscript,
 *     RichTextSuperscript, RichTextDateTime, RichTextCustomEmoji, RichTextMathematicalExpression,
 *     and arrays of them are kept in the quote; other rich text types are replaced with their text.
 *     If non-empty, then quote, quote_parse_mode and quote_entities are ignored.
 * @param quotePosition Position of the quote in the original message in UTF-16 code units. For
 *     quotes from rich messages, it is the position in the text formed by joining plain texts of
 *     all quotable texts of the message, separated by line feeds.
 * @param checklistTaskId Identifier of the specific checklist task to be replied to
 * @param pollOptionId Persistent identifier of the specific poll option to be replied to
 * @see <a href="https://core.telegram.org/bots/api#replyparameters">ReplyParameters in the Bot API</a>
 */
public record ReplyParameters(
    @JsonProperty("message_id") @Nullable Long messageId,
    @JsonProperty("chat_id") @Nullable ChatId chatId,
    @JsonProperty("ephemeral_message_id") @Nullable Long ephemeralMessageId,
    @JsonProperty("allow_sending_without_reply") @Nullable Boolean allowSendingWithoutReply,
    @JsonProperty("quote") @Nullable String quote,
    @JsonProperty("quote_parse_mode") @Nullable ParseMode quoteParseMode,
    @JsonProperty("quote_entities") @Nullable List<MessageEntity> quoteEntities,
    @JsonProperty("quote_rich_texts") @Nullable List<RichText> quoteRichTexts,
    @JsonProperty("quote_position") @Nullable Long quotePosition,
    @JsonProperty("checklist_task_id") @Nullable Long checklistTaskId,
    @JsonProperty("poll_option_id") @Nullable String pollOptionId
) {

    public static ReplyParameters of() {
        return new ReplyParameters(null, null, null, null, null, null, null, null, null, null, null);
    }

    public ReplyParameters withMessageId(@Nullable Long messageId) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withChatId(@Nullable ChatId chatId) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withEphemeralMessageId(@Nullable Long ephemeralMessageId) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withAllowSendingWithoutReply(@Nullable Boolean allowSendingWithoutReply) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withQuote(@Nullable String quote) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withQuoteParseMode(@Nullable ParseMode quoteParseMode) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withQuoteEntities(@Nullable List<MessageEntity> quoteEntities) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withQuoteRichTexts(@Nullable List<RichText> quoteRichTexts) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withQuotePosition(@Nullable Long quotePosition) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withChecklistTaskId(@Nullable Long checklistTaskId) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }

    public ReplyParameters withPollOptionId(@Nullable String pollOptionId) {
        return new ReplyParameters(messageId, chatId, ephemeralMessageId, allowSendingWithoutReply, quote, quoteParseMode, quoteEntities, quoteRichTexts, quotePosition, checklistTaskId, pollOptionId);
    }
}
