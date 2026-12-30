package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Describes an inline message sent by a guest bot.
 *
 * @param inlineMessageId Identifier of the sent inline message
 * @see <a href="https://core.telegram.org/bots/api#sentguestmessage">SentGuestMessage in the Bot API</a>
 */
public record SentGuestMessage(
    @JsonProperty("inline_message_id") String inlineMessageId
) {

    public SentGuestMessage withInlineMessageId(String inlineMessageId) {
        return new SentGuestMessage(inlineMessageId);
    }
}
