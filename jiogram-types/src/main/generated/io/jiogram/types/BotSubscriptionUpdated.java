package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.User;

/**
 * This object contains information about changes to a user payment subscription toward the current
 * bot.
 *
 * @param user User who subscribed for payments toward the bot
 * @param invoicePayload Bot-specified invoice payload
 * @param state The new state of the subscription. Currently, it can be one of 'canceled' if the
 *     user canceled the subscription, 'active' if the user re-enabled a previously canceled
 *     subscription, or 'failed' if payment for the subscription failed.
 * @see <a href="https://core.telegram.org/bots/api#botsubscriptionupdated">BotSubscriptionUpdated in the Bot API</a>
 */
public record BotSubscriptionUpdated(
    @JsonProperty("user") User user,
    @JsonProperty("invoice_payload") String invoicePayload,
    @JsonProperty("state") String state
) {

    public BotSubscriptionUpdated withUser(User user) {
        return new BotSubscriptionUpdated(user, invoicePayload, state);
    }

    public BotSubscriptionUpdated withInvoicePayload(String invoicePayload) {
        return new BotSubscriptionUpdated(user, invoicePayload, state);
    }

    public BotSubscriptionUpdated withState(String state) {
        return new BotSubscriptionUpdated(user, invoicePayload, state);
    }
}
