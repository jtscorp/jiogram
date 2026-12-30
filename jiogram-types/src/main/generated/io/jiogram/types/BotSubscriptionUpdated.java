package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.User;
import java.util.Objects;

/**
 * This object contains information about changes to a user payment subscription toward the current
 * bot.
 *
 * @see <a href="https://core.telegram.org/bots/api#botsubscriptionupdated">BotSubscriptionUpdated in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class BotSubscriptionUpdated {

    @JsonProperty("user")
    private final User user;

    @JsonProperty("invoice_payload")
    private final String invoicePayload;

    @JsonProperty("state")
    private final String state;

    /**
     * Creates a new {@code BotSubscriptionUpdated} instance.
     *
     * @param user User who subscribed for payments toward the bot
     * @param invoicePayload Bot-specified invoice payload
     * @param state The new state of the subscription. Currently, it can be one of 'canceled' if the
     *     user canceled the subscription, 'active' if the user re-enabled a previously canceled
     *     subscription, or 'failed' if payment for the subscription failed.
     */
    @JsonCreator
    public BotSubscriptionUpdated(
            @JsonProperty("user") User user,
            @JsonProperty("invoice_payload") String invoicePayload,
            @JsonProperty("state") String state) {
        this.user = user;
        this.invoicePayload = invoicePayload;
        this.state = state;
    }

    /**
     * User who subscribed for payments toward the bot
     */
    public User user() {
        return user;
    }

    /**
     * Bot-specified invoice payload
     */
    public String invoicePayload() {
        return invoicePayload;
    }

    /**
     * The new state of the subscription. Currently, it can be one of 'canceled' if the user
     * canceled the subscription, 'active' if the user re-enabled a previously canceled
     * subscription, or 'failed' if payment for the subscription failed.
     */
    public String state() {
        return state;
    }

    public BotSubscriptionUpdated withUser(User user) {
        return new BotSubscriptionUpdated(user, invoicePayload, state);
    }

    public BotSubscriptionUpdated withInvoicePayload(String invoicePayload) {
        return new BotSubscriptionUpdated(user, invoicePayload, state);
    }

    public BotSubscriptionUpdated withState(String state) {
        return new BotSubscriptionUpdated(user, invoicePayload, state);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BotSubscriptionUpdated)) {
            return false;
        }
        BotSubscriptionUpdated that = (BotSubscriptionUpdated) o;
        return Objects.equals(this.user, that.user)
                && Objects.equals(this.invoicePayload, that.invoicePayload)
                && Objects.equals(this.state, that.state);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.user, this.invoicePayload, this.state);
    }

    @Override
    public String toString() {
        return "BotSubscriptionUpdated[user=" + this.user
                + ", invoicePayload=" + this.invoicePayload
                + ", state=" + this.state
                + "]";
    }
}
