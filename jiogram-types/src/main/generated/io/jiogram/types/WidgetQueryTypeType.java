package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Discriminator values for WidgetQueryType.
 */
public enum WidgetQueryTypeType {
    DATA("data"),
    SENT_TRANSACTION("sent_transaction"),
    SIGN_DATA("sign_data"),
    /** A value unknown to this library version; {@link #value()} returns {@code null}. */
    UNKNOWN(null);

    private final String value;

    WidgetQueryTypeType(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static WidgetQueryTypeType fromValue(String value) {
        for (WidgetQueryTypeType e : values()) {
            if (e.value != null && e.value.equals(value)) {
                return e;
            }
        }
        return UNKNOWN;
    }
}
