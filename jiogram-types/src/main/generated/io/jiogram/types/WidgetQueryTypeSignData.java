package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.WidgetQueryTypeType;
import io.jiogram.types.WidgetQueryWallet;

/**
 * The query contains data signed by a TON wallet of the user who sent the query. The data is signed
 * for the domain bot&lt;bot_id&gt;, where &lt;bot_id&gt; is the identifier of the bot.
 *
 * @param type Type of the query, always 'sign_data'
 * @param wallet The wallet that signed the data
 * @param signData JSON-serialized signed data
 * @see <a href="https://core.telegram.org/bots/api#widgetquerytypesigndata">WidgetQueryTypeSignData in the Bot API</a>
 */
public record WidgetQueryTypeSignData(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) WidgetQueryTypeType type,
    @JsonProperty("wallet") WidgetQueryWallet wallet,
    @JsonProperty("sign_data") String signData
) implements WidgetQueryType {

    public static WidgetQueryTypeSignData of(WidgetQueryWallet wallet, String signData) {
        return new WidgetQueryTypeSignData(WidgetQueryTypeType.SIGN_DATA, wallet, signData);
    }

    public WidgetQueryTypeSignData withWallet(WidgetQueryWallet wallet) {
        return new WidgetQueryTypeSignData(type, wallet, signData);
    }

    public WidgetQueryTypeSignData withSignData(String signData) {
        return new WidgetQueryTypeSignData(type, wallet, signData);
    }
}
