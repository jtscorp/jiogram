package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TonWalletCard;
import io.jiogram.types.WidgetQueryTypeType;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * The query contains data for the bot.
 *
 * @see <a href="https://core.telegram.org/bots/api#widgetquerytypedata">WidgetQueryTypeData in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class WidgetQueryTypeData implements WidgetQueryType {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final WidgetQueryTypeType type;

    @JsonProperty("wallet_card")
    private final @Nullable TonWalletCard walletCard;

    /**
     * Creates a new {@code WidgetQueryTypeData} instance.
     *
     * @param type Type of the query, always 'data'
     * @param walletCard TON wallet card of the user who sent the query, if it was sent to the bot
     *     along with the query
     */
    @JsonCreator
    public WidgetQueryTypeData(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) WidgetQueryTypeType type,
            @JsonProperty("wallet_card") @Nullable TonWalletCard walletCard) {
        this.type = type;
        this.walletCard = walletCard;
    }

    public static WidgetQueryTypeData of() {
        return new WidgetQueryTypeData(WidgetQueryTypeType.DATA, null);
    }

    /**
     * Type of the query, always 'data'
     */
    public WidgetQueryTypeType type() {
        return type;
    }

    /**
     * TON wallet card of the user who sent the query, if it was sent to the bot along with the
     * query
     */
    public @Nullable TonWalletCard walletCard() {
        return walletCard;
    }

    public WidgetQueryTypeData withWalletCard(@Nullable TonWalletCard walletCard) {
        return new WidgetQueryTypeData(type, walletCard);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WidgetQueryTypeData)) {
            return false;
        }
        WidgetQueryTypeData that = (WidgetQueryTypeData) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.walletCard, that.walletCard);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.walletCard);
    }

    @Override
    public String toString() {
        return "WidgetQueryTypeData[type=" + this.type
                + ", walletCard=" + this.walletCard
                + "]";
    }
}
