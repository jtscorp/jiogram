package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TonWalletCardSticker;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object describes a TON wallet card, which is shown on the profile page of a user to
 * everyone.
 *
 * @param address Address of the wallet
 * @param amount Balance of the wallet, in the smallest units of the cryptocurrency, as a decimal
 *     number
 * @param stickers Stickers placed on the card
 * @param backgroundNftAddress Address of the NFT of one of the stickers, whose colors must be used
 *     for the card background; omitted if the default background must be used
 * @see <a href="https://core.telegram.org/bots/api#tonwalletcard">TonWalletCard in the Bot API</a>
 */
public record TonWalletCard(
    @JsonProperty("address") String address,
    @JsonProperty("amount") String amount,
    @JsonProperty("stickers") List<TonWalletCardSticker> stickers,
    @JsonProperty("background_nft_address") @Nullable String backgroundNftAddress
) {

    public static TonWalletCard of(String address, String amount, List<TonWalletCardSticker> stickers) {
        return new TonWalletCard(address, amount, stickers, null);
    }

    public TonWalletCard withAddress(String address) {
        return new TonWalletCard(address, amount, stickers, backgroundNftAddress);
    }

    public TonWalletCard withAmount(String amount) {
        return new TonWalletCard(address, amount, stickers, backgroundNftAddress);
    }

    public TonWalletCard withStickers(List<TonWalletCardSticker> stickers) {
        return new TonWalletCard(address, amount, stickers, backgroundNftAddress);
    }

    public TonWalletCard withBackgroundNftAddress(@Nullable String backgroundNftAddress) {
        return new TonWalletCard(address, amount, stickers, backgroundNftAddress);
    }
}
