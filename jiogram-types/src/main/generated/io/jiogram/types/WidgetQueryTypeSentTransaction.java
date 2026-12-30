package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.WidgetQueryTypeType;
import io.jiogram.types.WidgetQueryWallet;

/**
 * The query notifies the bot about a transaction sent from a TON wallet of the user who sent the
 * query.
 *
 * @param type Type of the query, always 'sent_transaction'
 * @param wallet The wallet from which the transaction was sent
 * @param msgHash Value of msg_hash of the transaction
 * @see <a href="https://core.telegram.org/bots/api#widgetquerytypesenttransaction">WidgetQueryTypeSentTransaction in the Bot API</a>
 */
public record WidgetQueryTypeSentTransaction(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) WidgetQueryTypeType type,
    @JsonProperty("wallet") WidgetQueryWallet wallet,
    @JsonProperty("msg_hash") String msgHash
) implements WidgetQueryType {

    public static WidgetQueryTypeSentTransaction of(WidgetQueryWallet wallet, String msgHash) {
        return new WidgetQueryTypeSentTransaction(WidgetQueryTypeType.SENT_TRANSACTION, wallet, msgHash);
    }

    public WidgetQueryTypeSentTransaction withWallet(WidgetQueryWallet wallet) {
        return new WidgetQueryTypeSentTransaction(type, wallet, msgHash);
    }

    public WidgetQueryTypeSentTransaction withMsgHash(String msgHash) {
        return new WidgetQueryTypeSentTransaction(type, wallet, msgHash);
    }
}
