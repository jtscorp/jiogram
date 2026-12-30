package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Describes an inline message sent by a guest bot.
 *
 * @see <a href="https://core.telegram.org/bots/api#sentguestmessage">SentGuestMessage in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SentGuestMessage {

    @JsonProperty("inline_message_id")
    private final String inlineMessageId;

    /**
     * Creates a new {@code SentGuestMessage} instance.
     *
     * @param inlineMessageId Identifier of the sent inline message
     */
    @JsonCreator
    public SentGuestMessage(
            @JsonProperty("inline_message_id") String inlineMessageId) {
        this.inlineMessageId = inlineMessageId;
    }

    /**
     * Identifier of the sent inline message
     */
    public String inlineMessageId() {
        return inlineMessageId;
    }

    public SentGuestMessage withInlineMessageId(String inlineMessageId) {
        return new SentGuestMessage(inlineMessageId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SentGuestMessage)) {
            return false;
        }
        SentGuestMessage that = (SentGuestMessage) o;
        return Objects.equals(this.inlineMessageId, that.inlineMessageId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.inlineMessageId);
    }

    @Override
    public String toString() {
        return "SentGuestMessage[inlineMessageId=" + this.inlineMessageId
                + "]";
    }
}
