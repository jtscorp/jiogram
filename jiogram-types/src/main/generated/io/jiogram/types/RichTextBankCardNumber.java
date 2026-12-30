package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * A text with a bank card number.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextbankcardnumber">RichTextBankCardNumber in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextBankCardNumber implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("bank_card_number")
    private final String bankCardNumber;

    /**
     * Creates a new {@code RichTextBankCardNumber} instance.
     *
     * @param type Type of the rich text, always 'bank_card_number'
     * @param text The text
     * @param bankCardNumber The bank card number
     */
    @JsonCreator
    public RichTextBankCardNumber(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("bank_card_number") String bankCardNumber) {
        this.type = type;
        this.text = text;
        this.bankCardNumber = bankCardNumber;
    }

    public static RichTextBankCardNumber of(RichText text, String bankCardNumber) {
        return new RichTextBankCardNumber(RichTextType.BANK_CARD_NUMBER, text, bankCardNumber);
    }

    /**
     * Type of the rich text, always 'bank_card_number'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The text
     */
    public RichText text() {
        return text;
    }

    /**
     * The bank card number
     */
    public String bankCardNumber() {
        return bankCardNumber;
    }

    public RichTextBankCardNumber withText(RichText text) {
        return new RichTextBankCardNumber(type, text, bankCardNumber);
    }

    public RichTextBankCardNumber withBankCardNumber(String bankCardNumber) {
        return new RichTextBankCardNumber(type, text, bankCardNumber);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextBankCardNumber)) {
            return false;
        }
        RichTextBankCardNumber that = (RichTextBankCardNumber) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.bankCardNumber, that.bankCardNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.bankCardNumber);
    }

    @Override
    public String toString() {
        return "RichTextBankCardNumber[type=" + this.type
                + ", text=" + this.text
                + ", bankCardNumber=" + this.bankCardNumber
                + "]";
    }
}
