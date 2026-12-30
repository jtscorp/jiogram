package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TonWalletCard;
import io.jiogram.types.WidgetQueryTypeType;
import org.jspecify.annotations.Nullable;

/**
 * The query contains data for the bot.
 *
 * @param type Type of the query, always 'data'
 * @param walletCard TON wallet card of the user who sent the query, if it was sent to the bot along
 *     with the query
 * @see <a href="https://core.telegram.org/bots/api#widgetquerytypedata">WidgetQueryTypeData in the Bot API</a>
 */
public record WidgetQueryTypeData(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) WidgetQueryTypeType type,
    @JsonProperty("wallet_card") @Nullable TonWalletCard walletCard
) implements WidgetQueryType {

    public static WidgetQueryTypeData of() {
        return new WidgetQueryTypeData(WidgetQueryTypeType.DATA, null);
    }

    public WidgetQueryTypeData withWalletCard(@Nullable TonWalletCard walletCard) {
        return new WidgetQueryTypeData(type, walletCard);
    }
}
