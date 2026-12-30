package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import java.util.Objects;

/**
 * A divider, corresponding to the HTML tag &lt;hr/&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockdivider">RichBlockDivider in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockDivider implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    /**
     * Creates a new {@code RichBlockDivider} instance.
     *
     * @param type Type of the block, always 'divider'
     */
    @JsonCreator
    public RichBlockDivider(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type) {
        this.type = type;
    }

    public static RichBlockDivider of() {
        return new RichBlockDivider(RichBlockType.DIVIDER);
    }

    /**
     * Type of the block, always 'divider'
     */
    public RichBlockType type() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockDivider)) {
            return false;
        }
        RichBlockDivider that = (RichBlockDivider) o;
        return Objects.equals(this.type, that.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type);
    }

    @Override
    public String toString() {
        return "RichBlockDivider[type=" + this.type
                + "]";
    }
}
