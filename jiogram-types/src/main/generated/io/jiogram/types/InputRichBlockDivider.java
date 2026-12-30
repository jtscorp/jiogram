package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import java.util.Objects;

/**
 * A divider, corresponding to the HTML tag &lt;hr/&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockdivider">InputRichBlockDivider in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockDivider implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    /**
     * Creates a new {@code InputRichBlockDivider} instance.
     *
     * @param type Type of the block, always 'divider'
     */
    @JsonCreator
    public InputRichBlockDivider(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type) {
        this.type = type;
    }

    public static InputRichBlockDivider of() {
        return new InputRichBlockDivider(InputRichBlockType.DIVIDER);
    }

    /**
     * Type of the block, always 'divider'
     */
    public InputRichBlockType type() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockDivider)) {
            return false;
        }
        InputRichBlockDivider that = (InputRichBlockDivider) o;
        return Objects.equals(this.type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type);
    }

    @Override
    public String toString() {
        return "InputRichBlockDivider[type=" + this.type
                + "]";
    }
}
