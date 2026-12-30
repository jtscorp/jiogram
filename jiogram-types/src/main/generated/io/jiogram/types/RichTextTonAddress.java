package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * An address in the TON blockchain.
 *
 * @param type Type of the rich text, always 'ton_address'
 * @param text Text of the address
 * @param address The address
 * @see <a href="https://core.telegram.org/bots/api#richtexttonaddress">RichTextTonAddress in the Bot API</a>
 */
@JsonDeserialize
public record RichTextTonAddress(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("address") String address
) implements RichText {

    public static RichTextTonAddress of(RichText text, String address) {
        return new RichTextTonAddress(RichTextType.TON_ADDRESS, text, address);
    }

    public RichTextTonAddress withText(RichText text) {
        return new RichTextTonAddress(type, text, address);
    }

    public RichTextTonAddress withAddress(String address) {
        return new RichTextTonAddress(type, text, address);
    }
}
