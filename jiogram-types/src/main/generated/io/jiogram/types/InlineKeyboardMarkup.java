package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InlineKeyboardButton;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object represents an inline keyboard that appears right next to the message it belongs to.
 *
 * @param inlineKeyboard Array of button rows, each represented by an Array of InlineKeyboardButton
 *     objects
 * @param forceReply Pass True if the reply interface must be shown to the user, as if they had
 *     manually selected the bot's message and tapped 'Reply'. The value of the field can't be
 *     changed when the inline keyboard is edited.
 * @see <a href="https://core.telegram.org/bots/api#inlinekeyboardmarkup">InlineKeyboardMarkup in the Bot API</a>
 */
public record InlineKeyboardMarkup(
    @JsonProperty("inline_keyboard") List<List<InlineKeyboardButton>> inlineKeyboard,
    @JsonProperty("force_reply") @Nullable Boolean forceReply
) implements ReplyMarkup {

    public static InlineKeyboardMarkup of(List<List<InlineKeyboardButton>> inlineKeyboard) {
        return new InlineKeyboardMarkup(inlineKeyboard, null);
    }

    public InlineKeyboardMarkup withInlineKeyboard(List<List<InlineKeyboardButton>> inlineKeyboard) {
        return new InlineKeyboardMarkup(inlineKeyboard, forceReply);
    }

    public InlineKeyboardMarkup withForceReply(@Nullable Boolean forceReply) {
        return new InlineKeyboardMarkup(inlineKeyboard, forceReply);
    }
}
