package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InlineKeyboardButton;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents an inline keyboard that appears right next to the message it belongs to.
 *
 * @see <a href="https://core.telegram.org/bots/api#inlinekeyboardmarkup">InlineKeyboardMarkup in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InlineKeyboardMarkup implements ReplyMarkup {

    @JsonProperty("inline_keyboard")
    private final List<List<InlineKeyboardButton>> inlineKeyboard;

    @JsonProperty("force_reply")
    private final @Nullable Boolean forceReply;

    /**
     * Creates a new {@code InlineKeyboardMarkup} instance.
     *
     * @param inlineKeyboard Array of button rows, each represented by an Array of
     *     InlineKeyboardButton objects
     * @param forceReply Pass True if the reply interface must be shown to the user, as if they had
     *     manually selected the bot's message and tapped 'Reply'. The value of the field can't be
     *     changed when the inline keyboard is edited.
     */
    @JsonCreator
    public InlineKeyboardMarkup(
            @JsonProperty("inline_keyboard") List<List<InlineKeyboardButton>> inlineKeyboard,
            @JsonProperty("force_reply") @Nullable Boolean forceReply) {
        this.inlineKeyboard = inlineKeyboard;
        this.forceReply = forceReply;
    }

    public static InlineKeyboardMarkup of(List<List<InlineKeyboardButton>> inlineKeyboard) {
        return new InlineKeyboardMarkup(inlineKeyboard, null);
    }

    /**
     * Array of button rows, each represented by an Array of InlineKeyboardButton objects
     */
    public List<List<InlineKeyboardButton>> inlineKeyboard() {
        return inlineKeyboard;
    }

    /**
     * Pass True if the reply interface must be shown to the user, as if they had manually selected
     * the bot's message and tapped 'Reply'. The value of the field can't be changed when the inline
     * keyboard is edited.
     */
    public @Nullable Boolean forceReply() {
        return forceReply;
    }

    public InlineKeyboardMarkup withInlineKeyboard(List<List<InlineKeyboardButton>> inlineKeyboard) {
        return new InlineKeyboardMarkup(inlineKeyboard, forceReply);
    }

    public InlineKeyboardMarkup withForceReply(@Nullable Boolean forceReply) {
        return new InlineKeyboardMarkup(inlineKeyboard, forceReply);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InlineKeyboardMarkup)) {
            return false;
        }
        InlineKeyboardMarkup that = (InlineKeyboardMarkup) o;
        return Objects.equals(this.inlineKeyboard, that.inlineKeyboard)
                && Objects.equals(this.forceReply, that.forceReply);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.inlineKeyboard, this.forceReply);
    }

    @Override
    public String toString() {
        return "InlineKeyboardMarkup[inlineKeyboard=" + this.inlineKeyboard
                + ", forceReply=" + this.forceReply
                + "]";
    }
}
