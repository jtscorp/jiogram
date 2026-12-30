package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import java.util.Objects;

/**
 * This object represents a rich formatted text. Currently, it can be either a String for plain
 * text, an Array of RichText, or any of the following types:
 * <br>- RichTextBold
 * <br>- RichTextItalic
 * <br>- RichTextUnderline
 * <br>- RichTextStrikethrough
 * <br>- RichTextSpoiler
 * <br>- RichTextDateTime
 * <br>- RichTextTextMention
 * <br>- RichTextSubscript
 * <br>- RichTextSuperscript
 * <br>- RichTextMarked
 * <br>- RichTextCode
 * <br>- RichTextCustomEmoji
 * <br>- RichTextMathematicalExpression
 * <br>- RichTextUrl
 * <br>- RichTextEmailAddress
 * <br>- RichTextPhoneNumber
 * <br>- RichTextBankCardNumber
 * <br>- RichTextTonAddress
 * <br>- RichTextMention
 * <br>- RichTextHashtag
 * <br>- RichTextCashtag
 * <br>- RichTextBotCommand
 * <br>- RichTextButton
 * <br>- RichTextAnchor
 * <br>- RichTextAnchorLink
 * <br>- RichTextReference
 * <br>- RichTextReferenceLink
 *
 * @see <a href="https://core.telegram.org/bots/api#richtext">RichText in the Bot API</a>
 */
@JsonDeserialize(using = RichTextDeserializer.class)
public sealed interface RichText permits RichText.Plain, RichText.Sequence, RichTextAnchor, RichTextAnchorLink, RichTextBankCardNumber, RichTextBold, RichTextBotCommand, RichTextButton, RichTextCashtag, RichTextCode, RichTextCustomEmoji, RichTextDateTime, RichTextEmailAddress, RichTextHashtag, RichTextItalic, RichTextMarked, RichTextMathematicalExpression, RichTextMention, RichTextPhoneNumber, RichTextReference, RichTextReferenceLink, RichTextSpoiler, RichTextStrikethrough, RichTextSubscript, RichTextSuperscript, RichTextTextMention, RichTextTonAddress, RichTextUnderline, RichTextUrl, RichTextUnknown {

    /** Creates a plain-text {@link RichText} value. */
    static RichText plain(String text) {
        return new Plain(text);
    }

    /** Creates a sequence of {@link RichText} values. */
    static RichText of(List<RichText> items) {
        return new Sequence(items);
    }

    /** Creates a sequence of {@link RichText} values. */
    static RichText of(RichText... items) {
        return new Sequence(List.of(items));
    }

    /** Plain string variant of {@link RichText}. */
    record Plain(@JsonValue String text) implements RichText {
        public Plain {
            Objects.requireNonNull(text, "text must not be null");
        }
    }

    /** Array-of-RichText variant of {@link RichText}. */
    record Sequence(@JsonValue List<RichText> items) implements RichText {
        public Sequence {
            items = List.copyOf(Objects.requireNonNull(items, "items must not be null"));
        }
    }
}
