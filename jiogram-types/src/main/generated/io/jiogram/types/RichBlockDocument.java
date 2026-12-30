package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Document;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import org.jspecify.annotations.Nullable;

/**
 * A block with a general file, corresponding to the custom HTML tag &lt;tg-document&gt;.
 *
 * @param type Type of the block, always 'document'
 * @param document The document
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockdocument">RichBlockDocument in the Bot API</a>
 */
public record RichBlockDocument(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("document") Document document,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockDocument of(Document document) {
        return new RichBlockDocument(RichBlockType.DOCUMENT, document, null);
    }

    public RichBlockDocument withDocument(Document document) {
        return new RichBlockDocument(type, document, caption);
    }

    public RichBlockDocument withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockDocument(type, document, caption);
    }
}
