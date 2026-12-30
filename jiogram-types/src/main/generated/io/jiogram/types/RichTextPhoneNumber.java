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
 * A text with a phone number.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextphonenumber">RichTextPhoneNumber in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextPhoneNumber implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("phone_number")
    private final String phoneNumber;

    /**
     * Creates a new {@code RichTextPhoneNumber} instance.
     *
     * @param type Type of the rich text, always 'phone_number'
     * @param text The text
     * @param phoneNumber The phone number
     */
    @JsonCreator
    public RichTextPhoneNumber(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("phone_number") String phoneNumber) {
        this.type = type;
        this.text = text;
        this.phoneNumber = phoneNumber;
    }

    public static RichTextPhoneNumber of(RichText text, String phoneNumber) {
        return new RichTextPhoneNumber(RichTextType.PHONE_NUMBER, text, phoneNumber);
    }

    /**
     * Type of the rich text, always 'phone_number'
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
     * The phone number
     */
    public String phoneNumber() {
        return phoneNumber;
    }

    public RichTextPhoneNumber withText(RichText text) {
        return new RichTextPhoneNumber(type, text, phoneNumber);
    }

    public RichTextPhoneNumber withPhoneNumber(String phoneNumber) {
        return new RichTextPhoneNumber(type, text, phoneNumber);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextPhoneNumber)) {
            return false;
        }
        RichTextPhoneNumber that = (RichTextPhoneNumber) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.phoneNumber, that.phoneNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.phoneNumber);
    }

    @Override
    public String toString() {
        return "RichTextPhoneNumber[type=" + this.type
                + ", text=" + this.text
                + ", phoneNumber=" + this.phoneNumber
                + "]";
    }
}
