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
 * A text with an email address.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextemailaddress">RichTextEmailAddress in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextEmailAddress implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("email_address")
    private final String emailAddress;

    /**
     * Creates a new {@code RichTextEmailAddress} instance.
     *
     * @param type Type of the rich text, always 'email_address'
     * @param text The text
     * @param emailAddress The email address
     */
    @JsonCreator
    public RichTextEmailAddress(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("email_address") String emailAddress) {
        this.type = type;
        this.text = text;
        this.emailAddress = emailAddress;
    }

    public static RichTextEmailAddress of(RichText text, String emailAddress) {
        return new RichTextEmailAddress(RichTextType.EMAIL_ADDRESS, text, emailAddress);
    }

    /**
     * Type of the rich text, always 'email_address'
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
     * The email address
     */
    public String emailAddress() {
        return emailAddress;
    }

    public RichTextEmailAddress withText(RichText text) {
        return new RichTextEmailAddress(type, text, emailAddress);
    }

    public RichTextEmailAddress withEmailAddress(String emailAddress) {
        return new RichTextEmailAddress(type, text, emailAddress);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextEmailAddress)) {
            return false;
        }
        RichTextEmailAddress that = (RichTextEmailAddress) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.emailAddress, that.emailAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.emailAddress);
    }

    @Override
    public String toString() {
        return "RichTextEmailAddress[type=" + this.type
                + ", text=" + this.text
                + ", emailAddress=" + this.emailAddress
                + "]";
    }
}
