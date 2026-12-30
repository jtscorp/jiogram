package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichMessage;
import java.util.Objects;

/**
 * Represents the content of a rich message to be sent as the result of an inline query.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichmessagecontent">InputRichMessageContent in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichMessageContent implements InputMessageContent {

    @JsonProperty("rich_message")
    private final InputRichMessage richMessage;

    /**
     * Creates a new {@code InputRichMessageContent} instance.
     *
     * @param richMessage The message to be sent. Only previously uploaded files may be used in the
     *     message.
     */
    @JsonCreator
    public InputRichMessageContent(
            @JsonProperty("rich_message") InputRichMessage richMessage) {
        this.richMessage = richMessage;
    }

    /**
     * The message to be sent. Only previously uploaded files may be used in the message.
     */
    public InputRichMessage richMessage() {
        return richMessage;
    }

    public InputRichMessageContent withRichMessage(InputRichMessage richMessage) {
        return new InputRichMessageContent(richMessage);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichMessageContent)) {
            return false;
        }
        InputRichMessageContent that = (InputRichMessageContent) o;
        return Objects.equals(this.richMessage, that.richMessage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.richMessage);
    }

    @Override
    public String toString() {
        return "InputRichMessageContent[richMessage=" + this.richMessage
                + "]";
    }
}
