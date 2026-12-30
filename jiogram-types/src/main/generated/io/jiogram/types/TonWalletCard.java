package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TonWalletCardSticker;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object describes a TON wallet card, which is shown on the profile page of a user to
 * everyone.
 *
 * @see <a href="https://core.telegram.org/bots/api#tonwalletcard">TonWalletCard in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class TonWalletCard {

    @JsonProperty("address")
    private final String address;

    @JsonProperty("amount")
    private final String amount;

    @JsonProperty("stickers")
    private final List<TonWalletCardSticker> stickers;

    @JsonProperty("background_nft_address")
    private final @Nullable String backgroundNftAddress;

    /**
     * Creates a new {@code TonWalletCard} instance.
     *
     * @param address Address of the wallet
     * @param amount Balance of the wallet, in the smallest units of the cryptocurrency, as a
     *     decimal number
     * @param stickers Stickers placed on the card
     * @param backgroundNftAddress Address of the NFT of one of the stickers, whose colors must be
     *     used for the card background; omitted if the default background must be used
     */
    @JsonCreator
    public TonWalletCard(
            @JsonProperty("address") String address,
            @JsonProperty("amount") String amount,
            @JsonProperty("stickers") List<TonWalletCardSticker> stickers,
            @JsonProperty("background_nft_address") @Nullable String backgroundNftAddress) {
        this.address = address;
        this.amount = amount;
        this.stickers = stickers;
        this.backgroundNftAddress = backgroundNftAddress;
    }

    public static TonWalletCard of(String address, String amount, List<TonWalletCardSticker> stickers) {
        return new TonWalletCard(address, amount, stickers, null);
    }

    /**
     * Address of the wallet
     */
    public String address() {
        return address;
    }

    /**
     * Balance of the wallet, in the smallest units of the cryptocurrency, as a decimal number
     */
    public String amount() {
        return amount;
    }

    /**
     * Stickers placed on the card
     */
    public List<TonWalletCardSticker> stickers() {
        return stickers;
    }

    /**
     * Address of the NFT of one of the stickers, whose colors must be used for the card background;
     * omitted if the default background must be used
     */
    public @Nullable String backgroundNftAddress() {
        return backgroundNftAddress;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TonWalletCard)) {
            return false;
        }
        TonWalletCard that = (TonWalletCard) o;
        return Objects.equals(this.address, that.address)
                && Objects.equals(this.amount, that.amount)
                && Objects.equals(this.stickers, that.stickers)
                && Objects.equals(this.backgroundNftAddress, that.backgroundNftAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.address, this.amount, this.stickers, this.backgroundNftAddress);
    }

    @Override
    public String toString() {
        return "TonWalletCard[address=" + this.address
                + ", amount=" + this.amount
                + ", stickers=" + this.stickers
                + ", backgroundNftAddress=" + this.backgroundNftAddress
                + "]";
    }
}
