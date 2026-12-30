package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * An anchor.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextanchor">RichTextAnchor in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextAnchor implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("name")
    private final String name;

    /**
     * Creates a new {@code RichTextAnchor} instance.
     *
     * @param type Type of the rich text, always 'anchor'
     * @param name The name of the anchor
     */
    @JsonCreator
    public RichTextAnchor(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("name") String name) {
        this.type = type;
        this.name = name;
    }

    public static RichTextAnchor of(String name) {
        return new RichTextAnchor(RichTextType.ANCHOR, name);
    }

    /**
     * Type of the rich text, always 'anchor'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The name of the anchor
     */
    public String name() {
        return name;
    }

    public RichTextAnchor withName(String name) {
        return new RichTextAnchor(type, name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextAnchor)) {
            return false;
        }
        RichTextAnchor that = (RichTextAnchor) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.name);
    }

    @Override
    public String toString() {
        return "RichTextAnchor[type=" + this.type
                + ", name=" + this.name
                + "]";
    }
}
