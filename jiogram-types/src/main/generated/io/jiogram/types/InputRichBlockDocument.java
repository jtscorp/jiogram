package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaDocument;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import org.jspecify.annotations.Nullable;

/**
 * A block with a general file, corresponding to the custom HTML tag &lt;tg-document&gt;.
 *
 * @param type Type of the block, always 'document'
 * @param document The document. Caption is ignored.
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockdocument">InputRichBlockDocument in the Bot API</a>
 */
public record InputRichBlockDocument(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("document") InputMediaDocument document,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockDocument of(InputMediaDocument document) {
        return new InputRichBlockDocument(InputRichBlockType.DOCUMENT, document, null);
    }

    public InputRichBlockDocument withDocument(InputMediaDocument document) {
        return new InputRichBlockDocument(type, document, caption);
    }

    public InputRichBlockDocument withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockDocument(type, document, caption);
    }
}
