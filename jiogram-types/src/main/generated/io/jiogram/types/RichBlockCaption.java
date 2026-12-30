package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichText;
import org.jspecify.annotations.Nullable;

/**
 * Caption of a rich formatted block.
 *
 * @param text Block caption
 * @param credit Block credit which corresponds to the HTML tag &lt;cite&gt;
 * @see <a href="https://core.telegram.org/bots/api#richblockcaption">RichBlockCaption in the Bot API</a>
 */
public record RichBlockCaption(
    @JsonProperty("text") RichText text,
    @JsonProperty("credit") @Nullable RichText credit
) {

    public static RichBlockCaption of(RichText text) {
        return new RichBlockCaption(text, null);
    }

    public RichBlockCaption withText(RichText text) {
        return new RichBlockCaption(text, credit);
    }

    public RichBlockCaption withCredit(@Nullable RichText credit) {
        return new RichBlockCaption(text, credit);
    }
}
