package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object describes a TON wallet of the user, which is used in a query from a widget.
 *
 * @see <a href="https://core.telegram.org/bots/api#widgetquerywallet">WidgetQueryWallet in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class WidgetQueryWallet {

    @JsonProperty("address")
    private final String address;

    @JsonProperty("amount")
    private final String amount;

    @JsonProperty("public_key")
    private final @Nullable String publicKey;

    @JsonProperty("state_init")
    private final @Nullable String stateInit;

    /**
     * Creates a new {@code WidgetQueryWallet} instance.
     *
     * @param address Address of the wallet
     * @param amount Balance of the wallet, in the smallest units of the cryptocurrency, as a
     *     decimal number
     * @param publicKey Hex-encoded public key of the wallet; omitted if unknown
     * @param stateInit Base64-encoded serialized StateInit of the wallet contract; omitted if and
     *     only if public_key is omitted
     */
    @JsonCreator
    public WidgetQueryWallet(
            @JsonProperty("address") String address,
            @JsonProperty("amount") String amount,
            @JsonProperty("public_key") @Nullable String publicKey,
            @JsonProperty("state_init") @Nullable String stateInit) {
        this.address = address;
        this.amount = amount;
        this.publicKey = publicKey;
        this.stateInit = stateInit;
    }

    public static WidgetQueryWallet of(String address, String amount) {
        return new WidgetQueryWallet(address, amount, null, null);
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
     * Hex-encoded public key of the wallet; omitted if unknown
     */
    public @Nullable String publicKey() {
        return publicKey;
    }

    /**
     * Base64-encoded serialized StateInit of the wallet contract; omitted if and only if public_key
     * is omitted
     */
    public @Nullable String stateInit() {
        return stateInit;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WidgetQueryWallet)) {
            return false;
        }
        WidgetQueryWallet that = (WidgetQueryWallet) o;
        return Objects.equals(this.address, that.address)
                && Objects.equals(this.amount, that.amount)
                && Objects.equals(this.publicKey, that.publicKey)
                && Objects.equals(this.stateInit, that.stateInit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.address, this.amount, this.publicKey, this.stateInit);
    }

    @Override
    public String toString() {
        return "WidgetQueryWallet[address=" + this.address
                + ", amount=" + this.amount
                + ", publicKey=" + this.publicKey
                + ", stateInit=" + this.stateInit
                + "]";
    }
}
