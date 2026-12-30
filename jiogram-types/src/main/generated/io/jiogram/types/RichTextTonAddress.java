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
 * An address in the TON blockchain.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtexttonaddress">RichTextTonAddress in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextTonAddress implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("address")
    private final String address;

    /**
     * Creates a new {@code RichTextTonAddress} instance.
     *
     * @param type Type of the rich text, always 'ton_address'
     * @param text Text of the address
     * @param address The address
     */
    @JsonCreator
    public RichTextTonAddress(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("address") String address) {
        this.type = type;
        this.text = text;
        this.address = address;
    }

    public static RichTextTonAddress of(RichText text, String address) {
        return new RichTextTonAddress(RichTextType.TON_ADDRESS, text, address);
    }

    /**
     * Type of the rich text, always 'ton_address'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * Text of the address
     */
    public RichText text() {
        return text;
    }

    /**
     * The address
     */
    public String address() {
        return address;
    }

    public RichTextTonAddress withText(RichText text) {
        return new RichTextTonAddress(type, text, address);
    }

    public RichTextTonAddress withAddress(String address) {
        return new RichTextTonAddress(type, text, address);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextTonAddress)) {
            return false;
        }
        RichTextTonAddress that = (RichTextTonAddress) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.address, that.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.address);
    }

    @Override
    public String toString() {
        return "RichTextTonAddress[type=" + this.type
                + ", text=" + this.text
                + ", address=" + this.address
                + "]";
    }
}
