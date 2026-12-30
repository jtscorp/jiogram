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
public interface RichText {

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
    final class Plain implements RichText {
        private final String text;

        public Plain(String text) {
            this.text = Objects.requireNonNull(text, "text must not be null");
        }

        @JsonValue
        public String text() {
            return text;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Plain)) return false;
            return text.equals(((Plain) o).text);
        }

        @Override
        public int hashCode() {
            return text.hashCode();
        }

        @Override
        public String toString() {
            return "Plain[text=" + text + "]";
        }
    }

    /** Array-of-RichText variant of {@link RichText}. */
    final class Sequence implements RichText {
        private final List<RichText> items;

        public Sequence(List<RichText> items) {
            this.items = List.copyOf(Objects.requireNonNull(items, "items must not be null"));
        }

        @JsonValue
        public List<RichText> items() {
            return items;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Sequence)) return false;
            return items.equals(((Sequence) o).items);
        }

        @Override
        public int hashCode() {
            return items.hashCode();
        }

        @Override
        public String toString() {
            return "Sequence[items=" + items + "]";
        }
    }
}
