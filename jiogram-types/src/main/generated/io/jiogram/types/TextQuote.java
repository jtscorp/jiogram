package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.RichText;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object contains information about the quoted part of a message that is replied to by the
 * given message.
 *
 * @param text Text of the quoted part of a message that is replied to by the given message; may be
 *     empty if the quote was chosen from a rich message
 * @param entities Special entities that appear in the quote. Currently, only bold, italic,
 *     underline, strikethrough, spoiler, custom_emoji, and date_time entities are kept in quotes.
 * @param richTexts Rich text of the quote if it was chosen from a rich message. May contain only
 *     plain text, RichTextBold, RichTextItalic, RichTextUnderline, RichTextStrikethrough,
 *     RichTextSpoiler, RichTextSubscript, RichTextSuperscript, RichTextDateTime,
 *     RichTextCustomEmoji, RichTextMathematicalExpression, and arrays of them.
 * @param position Approximate quote position in the original message in UTF-16 code units as
 *     specified by the sender. For quotes from rich messages, it is the position in the text formed
 *     by joining plain texts of all quotable texts of the message, separated by line feeds.
 * @param isManual True, if the quote was chosen manually by the message sender. Otherwise, the
 *     quote was added automatically by the server.
 * @see <a href="https://core.telegram.org/bots/api#textquote">TextQuote in the Bot API</a>
 */
public record TextQuote(
    @JsonProperty("text") String text,
    @JsonProperty("entities") @Nullable List<MessageEntity> entities,
    @JsonProperty("rich_texts") @Nullable List<RichText> richTexts,
    @JsonProperty("position") long position,
    @JsonProperty("is_manual") @Nullable Boolean isManual
) {

    public static TextQuote of(String text, long position) {
        return new TextQuote(text, null, null, position, null);
    }

    public TextQuote withText(String text) {
        return new TextQuote(text, entities, richTexts, position, isManual);
    }

    public TextQuote withEntities(@Nullable List<MessageEntity> entities) {
        return new TextQuote(text, entities, richTexts, position, isManual);
    }

    public TextQuote withRichTexts(@Nullable List<RichText> richTexts) {
        return new TextQuote(text, entities, richTexts, position, isManual);
    }

    public TextQuote withPosition(long position) {
        return new TextQuote(text, entities, richTexts, position, isManual);
    }

    public TextQuote withIsManual(@Nullable Boolean isManual) {
        return new TextQuote(text, entities, richTexts, position, isManual);
    }
}
