package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import java.util.Objects;

/**
 * A block with an anchor, corresponding to the HTML tag &lt;a&gt; with the attribute name.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockanchor">RichBlockAnchor in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockAnchor implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("name")
    private final String name;

    /**
     * Creates a new {@code RichBlockAnchor} instance.
     *
     * @param type Type of the block, always 'anchor'
     * @param name The name of the anchor
     */
    @JsonCreator
    public RichBlockAnchor(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("name") String name) {
        this.type = type;
        this.name = name;
    }

    public static RichBlockAnchor of(String name) {
        return new RichBlockAnchor(RichBlockType.ANCHOR, name);
    }

    /**
     * Type of the block, always 'anchor'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * The name of the anchor
     */
    public String name() {
        return name;
    }

    public RichBlockAnchor withName(String name) {
        return new RichBlockAnchor(type, name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockAnchor)) {
            return false;
        }
        RichBlockAnchor that = (RichBlockAnchor) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.name);
    }

    @Override
    public String toString() {
        return "RichBlockAnchor[type=" + this.type
                + ", name=" + this.name
                + "]";
    }
}
