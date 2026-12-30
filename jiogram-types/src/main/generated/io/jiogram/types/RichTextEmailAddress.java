package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * A text with an email address.
 *
 * @param type Type of the rich text, always 'email_address'
 * @param text The text
 * @param emailAddress The email address
 * @see <a href="https://core.telegram.org/bots/api#richtextemailaddress">RichTextEmailAddress in the Bot API</a>
 */
@JsonDeserialize
public record RichTextEmailAddress(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("email_address") String emailAddress
) implements RichText {

    public static RichTextEmailAddress of(RichText text, String emailAddress) {
        return new RichTextEmailAddress(RichTextType.EMAIL_ADDRESS, text, emailAddress);
    }

    public RichTextEmailAddress withText(RichText text) {
        return new RichTextEmailAddress(type, text, emailAddress);
    }

    public RichTextEmailAddress withEmailAddress(String emailAddress) {
        return new RichTextEmailAddress(type, text, emailAddress);
    }
}
