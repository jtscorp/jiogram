package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * This object represents an attribute of an NFT in the TON blockchain.
 *
 * @see <a href="https://core.telegram.org/bots/api#tonnftattribute">TonNftAttribute in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class TonNftAttribute {

    @JsonProperty("trait_type")
    private final String traitType;

    @JsonProperty("value")
    private final String value;

    /**
     * Creates a new {@code TonNftAttribute} instance.
     *
     * @param traitType Trait type of the attribute
     * @param value Value of the attribute
     */
    @JsonCreator
    public TonNftAttribute(
            @JsonProperty("trait_type") String traitType,
            @JsonProperty("value") String value) {
        this.traitType = traitType;
        this.value = value;
    }

    /**
     * Trait type of the attribute
     */
    public String traitType() {
        return traitType;
    }

    /**
     * Value of the attribute
     */
    public String value() {
        return value;
    }

    public TonNftAttribute withTraitType(String traitType) {
        return new TonNftAttribute(traitType, value);
    }

    public TonNftAttribute withValue(String value) {
        return new TonNftAttribute(traitType, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TonNftAttribute)) {
            return false;
        }
        TonNftAttribute that = (TonNftAttribute) o;
        return Objects.equals(this.traitType, that.traitType)
                && Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.traitType, this.value);
    }

    @Override
    public String toString() {
        return "TonNftAttribute[traitType=" + this.traitType
                + ", value=" + this.value
                + "]";
    }
}
