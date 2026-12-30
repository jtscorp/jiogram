package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Rich formatted message.
 *
 * @see <a href="https://core.telegram.org/bots/api#richmessage">RichMessage in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichMessage {

    @JsonProperty("blocks")
    private final List<RichBlock> blocks;

    @JsonProperty("is_rtl")
    private final @Nullable Boolean isRtl;

    /**
     * Creates a new {@code RichMessage} instance.
     *
     * @param blocks Content of the message
     * @param isRtl True, if the rich message must be shown right-to-left
     */
    @JsonCreator
    public RichMessage(
            @JsonProperty("blocks") List<RichBlock> blocks,
            @JsonProperty("is_rtl") @Nullable Boolean isRtl) {
        this.blocks = blocks;
        this.isRtl = isRtl;
    }

    public static RichMessage of(List<RichBlock> blocks) {
        return new RichMessage(blocks, null);
    }

    /**
     * Content of the message
     */
    public List<RichBlock> blocks() {
        return blocks;
    }

    /**
     * True, if the rich message must be shown right-to-left
     */
    public @Nullable Boolean isRtl() {
        return isRtl;
    }

    public RichMessage withBlocks(List<RichBlock> blocks) {
        return new RichMessage(blocks, isRtl);
    }

    public RichMessage withIsRtl(@Nullable Boolean isRtl) {
        return new RichMessage(blocks, isRtl);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichMessage)) {
            return false;
        }
        RichMessage that = (RichMessage) o;
        return Objects.equals(this.blocks, that.blocks)
                && Objects.equals(this.isRtl, that.isRtl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.blocks, this.isRtl);
    }

    @Override
    public String toString() {
        return "RichMessage[blocks=" + this.blocks
                + ", isRtl=" + this.isRtl
                + "]";
    }
}
