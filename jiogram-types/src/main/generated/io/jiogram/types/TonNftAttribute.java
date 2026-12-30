package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * This object represents an attribute of an NFT in the TON blockchain.
 *
 * @param traitType Trait type of the attribute
 * @param value Value of the attribute
 * @see <a href="https://core.telegram.org/bots/api#tonnftattribute">TonNftAttribute in the Bot API</a>
 */
public record TonNftAttribute(
    @JsonProperty("trait_type") String traitType,
    @JsonProperty("value") String value
) {

    public TonNftAttribute withTraitType(String traitType) {
        return new TonNftAttribute(traitType, value);
    }

    public TonNftAttribute withValue(String value) {
        return new TonNftAttribute(traitType, value);
    }
}
