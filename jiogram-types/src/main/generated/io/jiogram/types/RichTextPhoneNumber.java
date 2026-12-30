package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A text with a phone number.
 *
 * @param type Type of the rich text, always 'phone_number'
 * @param text The text
 * @param phoneNumber The phone number
 * @see <a href="https://core.telegram.org/bots/api#richtextphonenumber">RichTextPhoneNumber in the Bot API</a>
 */
@JsonDeserialize
public record RichTextPhoneNumber(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("phone_number") String phoneNumber
) implements RichText {

    public static RichTextPhoneNumber of(RichText text, String phoneNumber) {
        return new RichTextPhoneNumber(RichTextType.PHONE_NUMBER, text, phoneNumber);
    }

    public RichTextPhoneNumber withText(RichText text) {
        return new RichTextPhoneNumber(type, text, phoneNumber);
    }

    public RichTextPhoneNumber withPhoneNumber(String phoneNumber) {
        return new RichTextPhoneNumber(type, text, phoneNumber);
    }
}
