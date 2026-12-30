package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.AreaPosition;
import io.jiogram.types.TonNft;
import java.util.Objects;

/**
 * This object describes a sticker on a TON wallet card.
 *
 * @see <a href="https://core.telegram.org/bots/api#tonwalletcardsticker">TonWalletCardSticker in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class TonWalletCardSticker {

    @JsonProperty("position")
    private final AreaPosition position;

    @JsonProperty("nft")
    private final TonNft nft;

    /**
     * Creates a new {@code TonWalletCardSticker} instance.
     *
     * @param position Position of the sticker on the card
     * @param nft The NFT shown as the sticker
     */
    @JsonCreator
    public TonWalletCardSticker(
            @JsonProperty("position") AreaPosition position,
            @JsonProperty("nft") TonNft nft) {
        this.position = position;
        this.nft = nft;
    }

    /**
     * Position of the sticker on the card
     */
    public AreaPosition position() {
        return position;
    }

    /**
     * The NFT shown as the sticker
     */
    public TonNft nft() {
        return nft;
    }

    public TonWalletCardSticker withPosition(AreaPosition position) {
        return new TonWalletCardSticker(position, nft);
    }

    public TonWalletCardSticker withNft(TonNft nft) {
        return new TonWalletCardSticker(position, nft);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TonWalletCardSticker)) {
            return false;
        }
        TonWalletCardSticker that = (TonWalletCardSticker) o;
        return Objects.equals(this.position, that.position)
                && Objects.equals(this.nft, that.nft);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.position, this.nft);
    }

    @Override
    public String toString() {
        return "TonWalletCardSticker[position=" + this.position
                + ", nft=" + this.nft
                + "]";
    }
}
