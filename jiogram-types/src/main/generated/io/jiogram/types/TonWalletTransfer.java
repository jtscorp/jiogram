package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Describes a service message about a transfer with a TON wallet.
 *
 * @see <a href="https://core.telegram.org/bots/api#tonwallettransfer">TonWalletTransfer in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class TonWalletTransfer {

    @JsonProperty("transaction_id")
    private final String transactionId;

    @JsonProperty("peer_address")
    private final String peerAddress;

    @JsonProperty("amount")
    private final String amount;

    @JsonProperty("comment")
    private final @Nullable String comment;

    /**
     * Creates a new {@code TonWalletTransfer} instance.
     *
     * @param transactionId Unique identifier of the transaction; may be empty if the transfer
     *     hasn't been sent yet
     * @param peerAddress Address of the transfer peer in the TON blockchain
     * @param amount The amount of transferred cryptocurrency, in the smallest units of the
     *     cryptocurrency, as a decimal number; negative for outgoing transfers
     * @param comment Comment added to the transfer; omitted if the comment is encrypted
     */
    @JsonCreator
    public TonWalletTransfer(
            @JsonProperty("transaction_id") String transactionId,
            @JsonProperty("peer_address") String peerAddress,
            @JsonProperty("amount") String amount,
            @JsonProperty("comment") @Nullable String comment) {
        this.transactionId = transactionId;
        this.peerAddress = peerAddress;
        this.amount = amount;
        this.comment = comment;
    }

    public static TonWalletTransfer of(String transactionId, String peerAddress, String amount) {
        return new TonWalletTransfer(transactionId, peerAddress, amount, null);
    }

    /**
     * Unique identifier of the transaction; may be empty if the transfer hasn't been sent yet
     */
    public String transactionId() {
        return transactionId;
    }

    /**
     * Address of the transfer peer in the TON blockchain
     */
    public String peerAddress() {
        return peerAddress;
    }

    /**
     * The amount of transferred cryptocurrency, in the smallest units of the cryptocurrency, as a
     * decimal number; negative for outgoing transfers
     */
    public String amount() {
        return amount;
    }

    /**
     * Comment added to the transfer; omitted if the comment is encrypted
     */
    public @Nullable String comment() {
        return comment;
    }

    public TonWalletTransfer withTransactionId(String transactionId) {
        return new TonWalletTransfer(transactionId, peerAddress, amount, comment);
    }

    public TonWalletTransfer withPeerAddress(String peerAddress) {
        return new TonWalletTransfer(transactionId, peerAddress, amount, comment);
    }

    public TonWalletTransfer withAmount(String amount) {
        return new TonWalletTransfer(transactionId, peerAddress, amount, comment);
    }

    public TonWalletTransfer withComment(@Nullable String comment) {
        return new TonWalletTransfer(transactionId, peerAddress, amount, comment);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TonWalletTransfer)) {
            return false;
        }
        TonWalletTransfer that = (TonWalletTransfer) o;
        return Objects.equals(this.transactionId, that.transactionId)
                && Objects.equals(this.peerAddress, that.peerAddress)
                && Objects.equals(this.amount, that.amount)
                && Objects.equals(this.comment, that.comment);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.transactionId, this.peerAddress, this.amount, this.comment);
    }

    @Override
    public String toString() {
        return "TonWalletTransfer[transactionId=" + this.transactionId
                + ", peerAddress=" + this.peerAddress
                + ", amount=" + this.amount
                + ", comment=" + this.comment
                + "]";
    }
}
