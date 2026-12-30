package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * This object describes the type of a query from a widget. Currently, it can be one of
 * <br>- WidgetQueryTypeData
 * <br>- WidgetQueryTypeSignData
 * <br>- WidgetQueryTypeSentTransaction
 *
 * @see <a href="https://core.telegram.org/bots/api#widgetquerytype">WidgetQueryType in the Bot API</a>
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", visible = true, defaultImpl = WidgetQueryTypeUnknown.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = WidgetQueryTypeData.class, name = "data"),
    @JsonSubTypes.Type(value = WidgetQueryTypeSentTransaction.class, name = "sent_transaction"),
    @JsonSubTypes.Type(value = WidgetQueryTypeSignData.class, name = "sign_data")
})
public sealed interface WidgetQueryType permits WidgetQueryTypeData, WidgetQueryTypeSentTransaction, WidgetQueryTypeSignData, WidgetQueryTypeUnknown {}
