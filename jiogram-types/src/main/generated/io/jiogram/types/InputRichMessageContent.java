package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichMessage;

/**
 * Represents the content of a rich message to be sent as the result of an inline query.
 *
 * @param richMessage The message to be sent. Only previously uploaded files may be used in the
 *     message.
 * @see <a href="https://core.telegram.org/bots/api#inputrichmessagecontent">InputRichMessageContent in the Bot API</a>
 */
public record InputRichMessageContent(
    @JsonProperty("rich_message") InputRichMessage richMessage
) implements InputMessageContent {

    public InputRichMessageContent withRichMessage(InputRichMessage richMessage) {
        return new InputRichMessageContent(richMessage);
    }
}
