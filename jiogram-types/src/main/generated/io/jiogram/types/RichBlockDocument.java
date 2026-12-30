package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Document;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a general file, corresponding to the custom HTML tag &lt;tg-document&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockdocument">RichBlockDocument in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockDocument implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("document")
    private final Document document;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockDocument} instance.
     *
     * @param type Type of the block, always 'document'
     * @param document The document
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockDocument(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("document") Document document,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.document = document;
        this.caption = caption;
    }

    public static RichBlockDocument of(Document document) {
        return new RichBlockDocument(RichBlockType.DOCUMENT, document, null);
    }

    /**
     * Type of the block, always 'document'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * The document
     */
    public Document document() {
        return document;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
    }

    public RichBlockDocument withDocument(Document document) {
        return new RichBlockDocument(type, document, caption);
    }

    public RichBlockDocument withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockDocument(type, document, caption);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockDocument)) {
            return false;
        }
        RichBlockDocument that = (RichBlockDocument) o;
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
        return "RichBlockDocument[type=" + this.type
                + ", document=" + this.document
                + ", caption=" + this.caption
                + "]";
    }
}
