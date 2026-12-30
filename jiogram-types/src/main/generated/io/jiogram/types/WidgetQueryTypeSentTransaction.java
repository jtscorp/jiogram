package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.WidgetQueryTypeType;
import io.jiogram.types.WidgetQueryWallet;
import java.util.Objects;

/**
 * The query notifies the bot about a transaction sent from a TON wallet of the user who sent the
 * query.
 *
 * @see <a href="https://core.telegram.org/bots/api#widgetquerytypesenttransaction">WidgetQueryTypeSentTransaction in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class WidgetQueryTypeSentTransaction implements WidgetQueryType {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final WidgetQueryTypeType type;

    @JsonProperty("wallet")
    private final WidgetQueryWallet wallet;

    @JsonProperty("msg_hash")
    private final String msgHash;

    /**
     * Creates a new {@code WidgetQueryTypeSentTransaction} instance.
     *
     * @param type Type of the query, always 'sent_transaction'
     * @param wallet The wallet from which the transaction was sent
     * @param msgHash Value of msg_hash of the transaction
     */
    @JsonCreator
    public WidgetQueryTypeSentTransaction(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) WidgetQueryTypeType type,
            @JsonProperty("wallet") WidgetQueryWallet wallet,
            @JsonProperty("msg_hash") String msgHash) {
        this.type = type;
        this.wallet = wallet;
        this.msgHash = msgHash;
    }

    public static WidgetQueryTypeSentTransaction of(WidgetQueryWallet wallet, String msgHash) {
        return new WidgetQueryTypeSentTransaction(WidgetQueryTypeType.SENT_TRANSACTION, wallet, msgHash);
    }

    /**
     * Type of the query, always 'sent_transaction'
     */
    public WidgetQueryTypeType type() {
        return type;
    }

    /**
     * The wallet from which the transaction was sent
     */
    public WidgetQueryWallet wallet() {
        return wallet;
    }

    /**
     * Value of msg_hash of the transaction
     */
    public String msgHash() {
        return msgHash;
    }

    public WidgetQueryTypeSentTransaction withWallet(WidgetQueryWallet wallet) {
        return new WidgetQueryTypeSentTransaction(type, wallet, msgHash);
    }

    public WidgetQueryTypeSentTransaction withMsgHash(String msgHash) {
        return new WidgetQueryTypeSentTransaction(type, wallet, msgHash);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WidgetQueryTypeSentTransaction)) {
            return false;
        }
        WidgetQueryTypeSentTransaction that = (WidgetQueryTypeSentTransaction) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.wallet, that.wallet)
                && Objects.equals(this.msgHash, that.msgHash);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.wallet, this.msgHash);
    }

    @Override
    public String toString() {
        return "WidgetQueryTypeSentTransaction[type=" + this.type
                + ", wallet=" + this.wallet
                + ", msgHash=" + this.msgHash
                + "]";
    }
}
