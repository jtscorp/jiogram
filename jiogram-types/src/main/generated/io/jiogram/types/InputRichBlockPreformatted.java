package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichText;
import org.jspecify.annotations.Nullable;

/**
 * A preformatted text block, corresponding to the nested HTML tags &lt;pre&gt; and &lt;code&gt;.
 *
 * @param type Type of the block, always 'pre'
 * @param text Text of the block
 * @param language The programming language of the text
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockpreformatted">InputRichBlockPreformatted in the Bot API</a>
 */
public record InputRichBlockPreformatted(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("language") @Nullable String language
) implements InputRichBlock {

    public static InputRichBlockPreformatted of(RichText text) {
        return new InputRichBlockPreformatted(InputRichBlockType.PRE, text, null);
    }

    public InputRichBlockPreformatted withText(RichText text) {
        return new InputRichBlockPreformatted(type, text, language);
    }

    public InputRichBlockPreformatted withLanguage(@Nullable String language) {
        return new InputRichBlockPreformatted(type, text, language);
    }
}
