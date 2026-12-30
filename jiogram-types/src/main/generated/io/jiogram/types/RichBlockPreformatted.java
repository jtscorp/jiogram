package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import org.jspecify.annotations.Nullable;

/**
 * A preformatted text block, corresponding to the nested HTML tags &lt;pre&gt; and &lt;code&gt;.
 *
 * @param type Type of the block, always 'pre'
 * @param text Text of the block
 * @param language The programming language of the text
 * @see <a href="https://core.telegram.org/bots/api#richblockpreformatted">RichBlockPreformatted in the Bot API</a>
 */
public record RichBlockPreformatted(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("language") @Nullable String language
) implements RichBlock {

    public static RichBlockPreformatted of(RichText text) {
        return new RichBlockPreformatted(RichBlockType.PRE, text, null);
    }

    public RichBlockPreformatted withText(RichText text) {
        return new RichBlockPreformatted(type, text, language);
    }

    public RichBlockPreformatted withLanguage(@Nullable String language) {
        return new RichBlockPreformatted(type, text, language);
    }
}
