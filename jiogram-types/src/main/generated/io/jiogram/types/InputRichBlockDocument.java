package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputMediaDocument;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.RichBlockCaption;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a general file, corresponding to the custom HTML tag &lt;tg-document&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockdocument">InputRichBlockDocument in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockDocument implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("document")
    private final InputMediaDocument document;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockDocument} instance.
     *
     * @param type Type of the block, always 'document'
     * @param document The document. Caption is ignored.
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockDocument(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("document") InputMediaDocument document,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.document = document;
        this.caption = caption;
    }

    public static InputRichBlockDocument of(InputMediaDocument document) {
        return new InputRichBlockDocument(InputRichBlockType.DOCUMENT, document, null);
    }

    /**
     * Type of the block, always 'document'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * The document. Caption is ignored.
     */
    public InputMediaDocument document() {
        return document;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public InputRichBlockDocument withDocument(InputMediaDocument document) {
        return new InputRichBlockDocument(type, document, caption);
    }

    public InputRichBlockDocument withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockDocument(type, document, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockDocument)) {
            return false;
        }
        InputRichBlockDocument that = (InputRichBlockDocument) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.document, that.document)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.document, this.caption);
    }

    @Override
    public String toString() {
        return "InputRichBlockDocument[type=" + this.type
                + ", document=" + this.document
                + ", caption=" + this.caption
                + "]";
    }
}
