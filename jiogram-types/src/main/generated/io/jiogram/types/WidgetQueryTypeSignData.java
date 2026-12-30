package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.WidgetQueryTypeType;
import io.jiogram.types.WidgetQueryWallet;
import java.util.Objects;

/**
 * The query contains data signed by a TON wallet of the user who sent the query. The data is signed
 * for the domain bot&lt;bot_id&gt;, where &lt;bot_id&gt; is the identifier of the bot.
 *
 * @see <a href="https://core.telegram.org/bots/api#widgetquerytypesigndata">WidgetQueryTypeSignData in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class WidgetQueryTypeSignData implements WidgetQueryType {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final WidgetQueryTypeType type;

    @JsonProperty("wallet")
    private final WidgetQueryWallet wallet;

    @JsonProperty("sign_data")
    private final String signData;

    /**
     * Creates a new {@code WidgetQueryTypeSignData} instance.
     *
     * @param type Type of the query, always 'sign_data'
     * @param wallet The wallet that signed the data
     * @param signData JSON-serialized signed data
     */
    @JsonCreator
    public WidgetQueryTypeSignData(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) WidgetQueryTypeType type,
            @JsonProperty("wallet") WidgetQueryWallet wallet,
            @JsonProperty("sign_data") String signData) {
        this.type = type;
        this.wallet = wallet;
        this.signData = signData;
    }

    public static WidgetQueryTypeSignData of(WidgetQueryWallet wallet, String signData) {
        return new WidgetQueryTypeSignData(WidgetQueryTypeType.SIGN_DATA, wallet, signData);
    }

    /**
     * Type of the query, always 'sign_data'
     */
    public WidgetQueryTypeType type() {
        return type;
    }

    /**
     * The wallet that signed the data
     */
    public WidgetQueryWallet wallet() {
        return wallet;
    }

    /**
     * JSON-serialized signed data
     */
    public String signData() {
        return signData;
    }

    public WidgetQueryTypeSignData withWallet(WidgetQueryWallet wallet) {
        return new WidgetQueryTypeSignData(type, wallet, signData);
    }

    public WidgetQueryTypeSignData withSignData(String signData) {
        return new WidgetQueryTypeSignData(type, wallet, signData);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WidgetQueryTypeSignData)) {
            return false;
        }
        WidgetQueryTypeSignData that = (WidgetQueryTypeSignData) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.wallet, that.wallet)
                && Objects.equals(this.signData, that.signData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.wallet, this.signData);
    }

    @Override
    public String toString() {
        return "WidgetQueryTypeSignData[type=" + this.type
                + ", wallet=" + this.wallet
                + ", signData=" + this.signData
                + "]";
    }
}
