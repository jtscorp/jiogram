package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A text with a bank card number.
 *
 * @param type Type of the rich text, always 'bank_card_number'
 * @param text The text
 * @param bankCardNumber The bank card number
 * @see <a href="https://core.telegram.org/bots/api#richtextbankcardnumber">RichTextBankCardNumber in the Bot API</a>
 */
@JsonDeserialize
public record RichTextBankCardNumber(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("bank_card_number") String bankCardNumber
) implements RichText {

    public static RichTextBankCardNumber of(RichText text, String bankCardNumber) {
        return new RichTextBankCardNumber(RichTextType.BANK_CARD_NUMBER, text, bankCardNumber);
    }

    public RichTextBankCardNumber withText(RichText text) {
        return new RichTextBankCardNumber(type, text, bankCardNumber);
    }

    public RichTextBankCardNumber withBankCardNumber(String bankCardNumber) {
        return new RichTextBankCardNumber(type, text, bankCardNumber);
    }
}
