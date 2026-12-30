package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * This object describes a TON wallet of the user, which is used in a query from a widget.
 *
 * @param address Address of the wallet
 * @param amount Balance of the wallet, in the smallest units of the cryptocurrency, as a decimal
 *     number
 * @param publicKey Hex-encoded public key of the wallet; omitted if unknown
 * @param stateInit Base64-encoded serialized StateInit of the wallet contract; omitted if and only
 *     if public_key is omitted
 * @see <a href="https://core.telegram.org/bots/api#widgetquerywallet">WidgetQueryWallet in the Bot API</a>
 */
public record WidgetQueryWallet(
    @JsonProperty("address") String address,
    @JsonProperty("amount") String amount,
    @JsonProperty("public_key") @Nullable String publicKey,
    @JsonProperty("state_init") @Nullable String stateInit
) {

    public static WidgetQueryWallet of(String address, String amount) {
        return new WidgetQueryWallet(address, amount, null, null);
    }

    public WidgetQueryWallet withAddress(String address) {
        return new WidgetQueryWallet(address, amount, publicKey, stateInit);
    }

    public WidgetQueryWallet withAmount(String amount) {
        return new WidgetQueryWallet(address, amount, publicKey, stateInit);
    }

    public WidgetQueryWallet withPublicKey(@Nullable String publicKey) {
        return new WidgetQueryWallet(address, amount, publicKey, stateInit);
    }

    public WidgetQueryWallet withStateInit(@Nullable String stateInit) {
        return new WidgetQueryWallet(address, amount, publicKey, stateInit);
    }
}
