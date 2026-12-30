package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.AreaPosition;
import io.jiogram.types.TonNft;

/**
 * This object describes a sticker on a TON wallet card.
 *
 * @param position Position of the sticker on the card
 * @param nft The NFT shown as the sticker
 * @see <a href="https://core.telegram.org/bots/api#tonwalletcardsticker">TonWalletCardSticker in the Bot API</a>
 */
public record TonWalletCardSticker(
    @JsonProperty("position") AreaPosition position,
    @JsonProperty("nft") TonNft nft
) {

    public TonWalletCardSticker withPosition(AreaPosition position) {
        return new TonWalletCardSticker(position, nft);
    }

    public TonWalletCardSticker withNft(TonNft nft) {
        return new TonWalletCardSticker(position, nft);
    }
}
