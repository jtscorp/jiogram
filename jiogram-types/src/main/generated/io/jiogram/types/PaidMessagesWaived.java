package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

/**
 * Describes a service message about the sender of the message using a link of the other user, which
 * allows sending messages to the user without paying Telegram Stars. Currently holds no
 * information.
 *
 * @see <a href="https://core.telegram.org/bots/api#paidmessageswaived">PaidMessagesWaived in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class PaidMessagesWaived {

    /**
     * Creates a new {@code PaidMessagesWaived} instance.
     */
    public PaidMessagesWaived() {
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PaidMessagesWaived;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public String toString() {
        return "PaidMessagesWaived[]";
    }
}
