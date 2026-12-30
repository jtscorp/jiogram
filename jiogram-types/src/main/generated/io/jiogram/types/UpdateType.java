package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Types of updates.
 */
public enum UpdateType {
    MESSAGE("message"),
    EDITED_MESSAGE("edited_message"),
    CHANNEL_POST("channel_post"),
    EDITED_CHANNEL_POST("edited_channel_post"),
    BUSINESS_CONNECTION("business_connection"),
    BUSINESS_MESSAGE("business_message"),
    EDITED_BUSINESS_MESSAGE("edited_business_message"),
    DELETED_BUSINESS_MESSAGES("deleted_business_messages"),
    GUEST_MESSAGE("guest_message"),
    MESSAGE_REACTION("message_reaction"),
    MESSAGE_REACTION_COUNT("message_reaction_count"),
    INLINE_QUERY("inline_query"),
    CHOSEN_INLINE_RESULT("chosen_inline_result"),
    CALLBACK_QUERY("callback_query"),
    WIDGET_QUERY("widget_query"),
    SHARED_WIDGET_QUERY("shared_widget_query"),
    SHIPPING_QUERY("shipping_query"),
    PRE_CHECKOUT_QUERY("pre_checkout_query"),
    PURCHASED_PAID_MEDIA("purchased_paid_media"),
    POLL("poll"),
    POLL_ANSWER("poll_answer"),
    MY_CHAT_MEMBER("my_chat_member"),
    CHAT_MEMBER("chat_member"),
    CHAT_JOIN_REQUEST("chat_join_request"),
    CHAT_BOOST("chat_boost"),
    REMOVED_CHAT_BOOST("removed_chat_boost"),
    MANAGED_BOT("managed_bot"),
    SUBSCRIPTION("subscription"),
    STOPPED_MESSAGE_GENERATION("stopped_message_generation"),
    /** A value unknown to this library version; {@link #value()} returns {@code null}. */
    UNKNOWN(null);

    private final String value;

    UpdateType(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static UpdateType fromValue(String value) {
        for (UpdateType e : values()) {
            if (e.value != null && e.value.equals(value)) {
                return e;
            }
        }
        return UNKNOWN;
    }
}
