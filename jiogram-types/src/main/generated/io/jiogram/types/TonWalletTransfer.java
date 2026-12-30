package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

/**
 * Describes a service message about a transfer with a TON wallet.
 *
 * @param transactionId Unique identifier of the transaction; may be empty if the transfer hasn't
 *     been sent yet
 * @param peerAddress Address of the transfer peer in the TON blockchain
 * @param amount The amount of transferred cryptocurrency, in the smallest units of the
 *     cryptocurrency, as a decimal number; negative for outgoing transfers
 * @param comment Comment added to the transfer; omitted if the comment is encrypted
 * @see <a href="https://core.telegram.org/bots/api#tonwallettransfer">TonWalletTransfer in the Bot API</a>
 */
public record TonWalletTransfer(
    @JsonProperty("transaction_id") String transactionId,
    @JsonProperty("peer_address") String peerAddress,
    @JsonProperty("amount") String amount,
    @JsonProperty("comment") @Nullable String comment
) {

    public static TonWalletTransfer of(String transactionId, String peerAddress, String amount) {
        return new TonWalletTransfer(transactionId, peerAddress, amount, null);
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
}
