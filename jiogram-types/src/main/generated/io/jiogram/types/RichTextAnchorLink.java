package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * A link to an anchor.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextanchorlink">RichTextAnchorLink in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextAnchorLink implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("anchor_name")
    private final String anchorName;

    /**
     * Creates a new {@code RichTextAnchorLink} instance.
     *
     * @param type Type of the rich text, always 'anchor_link'
     * @param text The link text
     * @param anchorName The name of the anchor. If the name is empty, then the link brings back to
     *     the top of the message.
     */
    @JsonCreator
    public RichTextAnchorLink(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("anchor_name") String anchorName) {
        this.type = type;
        this.text = text;
        this.anchorName = anchorName;
    }

    public static RichTextAnchorLink of(RichText text, String anchorName) {
        return new RichTextAnchorLink(RichTextType.ANCHOR_LINK, text, anchorName);
    }

    /**
     * Type of the rich text, always 'anchor_link'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The link text
     */
    public RichText text() {
        return text;
    }

    /**
     * The name of the anchor. If the name is empty, then the link brings back to the top of the
     * message.
     */
    public String anchorName() {
        return anchorName;
    }

    public RichTextAnchorLink withText(RichText text) {
        return new RichTextAnchorLink(type, text, anchorName);
    }

    public RichTextAnchorLink withAnchorName(String anchorName) {
        return new RichTextAnchorLink(type, text, anchorName);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextAnchorLink)) {
            return false;
        }
        RichTextAnchorLink that = (RichTextAnchorLink) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.anchorName, that.anchorName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.anchorName);
    }

    @Override
    public String toString() {
        return "RichTextAnchorLink[type=" + this.type
                + ", text=" + this.text
                + ", anchorName=" + this.anchorName
                + "]";
    }
}
