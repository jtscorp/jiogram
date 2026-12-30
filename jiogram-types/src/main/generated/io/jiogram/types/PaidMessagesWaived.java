package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Describes a service message about the sender of the message using a link of the other user, which
 * allows sending messages to the user without paying Telegram Stars. Currently holds no
 * information.
 *
 * @see <a href="https://core.telegram.org/bots/api#paidmessageswaived">PaidMessagesWaived in the Bot API</a>
 */
public record PaidMessagesWaived(

) {}
