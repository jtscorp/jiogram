package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import java.util.Objects;

/**
 * A block with an anchor, corresponding to the HTML tag &lt;a&gt; with the attribute name.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockanchor">InputRichBlockAnchor in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockAnchor implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("name")
    private final String name;

    /**
     * Creates a new {@code InputRichBlockAnchor} instance.
     *
     * @param type Type of the block, always 'anchor'
     * @param name The name of the anchor
     */
    @JsonCreator
    public InputRichBlockAnchor(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("name") String name) {
        this.type = type;
        this.name = name;
    }

    public static InputRichBlockAnchor of(String name) {
        return new InputRichBlockAnchor(InputRichBlockType.ANCHOR, name);
    }

    /**
     * Type of the block, always 'anchor'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * The name of the anchor
     */
    public String name() {
        return name;
    }

    public InputRichBlockAnchor withName(String name) {
        return new InputRichBlockAnchor(type, name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockAnchor)) {
            return false;
        }
        InputRichBlockAnchor that = (InputRichBlockAnchor) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.name);
    }

    @Override
    public String toString() {
        return "InputRichBlockAnchor[type=" + this.type
                + ", name=" + this.name
                + "]";
    }
}
