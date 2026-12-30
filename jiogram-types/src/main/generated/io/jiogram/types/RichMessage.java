package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlock;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Rich formatted message.
 *
 * @param blocks Content of the message
 * @param isRtl True, if the rich message must be shown right-to-left
 * @see <a href="https://core.telegram.org/bots/api#richmessage">RichMessage in the Bot API</a>
 */
public record RichMessage(
    @JsonProperty("blocks") List<RichBlock> blocks,
    @JsonProperty("is_rtl") @Nullable Boolean isRtl
) {

    public static RichMessage of(List<RichBlock> blocks) {
        return new RichMessage(blocks, null);
    }

    public RichMessage withBlocks(List<RichBlock> blocks) {
        return new RichMessage(blocks, isRtl);
    }

    public RichMessage withIsRtl(@Nullable Boolean isRtl) {
        return new RichMessage(blocks, isRtl);
    }
}
