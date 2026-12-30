package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichMessageMedia;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Describes a rich message to be sent. Exactly one of the fields html, markdown, or blocks must be
 * used.
 *
 * @param blocks Content of the rich message to send described as a list of blocks
 * @param html Content of the rich message to send described using HTML formatting. See rich message
 *     formatting options for more details. Use media field to specify the media used in the
 *     message.
 * @param markdown Content of the rich message to send described using Markdown formatting. See rich
 *     message formatting options for more details. Use media field to specify the media used in the
 *     message.
 * @param media List of media that are specified in the markdown or html fields using
 *     tg://photo?id=, tg://video?id=, tg://document?id=, and tg://audio?id= links
 * @param isRtl Pass True if the rich message must be shown right-to-left
 * @param skipEntityDetection Pass True to skip automatic detection of entities (e.g., URLs, email
 *     addresses, username mentions, hashtags, cashtags, bot commands, or phone numbers) in the text
 * @see <a href="https://core.telegram.org/bots/api#inputrichmessage">InputRichMessage in the Bot API</a>
 */
public record InputRichMessage(
    @JsonProperty("blocks") @Nullable List<InputRichBlock> blocks,
    @JsonProperty("html") @Nullable String html,
    @JsonProperty("markdown") @Nullable String markdown,
    @JsonProperty("media") @Nullable List<InputRichMessageMedia> media,
    @JsonProperty("is_rtl") @Nullable Boolean isRtl,
    @JsonProperty("skip_entity_detection") @Nullable Boolean skipEntityDetection
) {

    public static InputRichMessage of() {
        return new InputRichMessage(null, null, null, null, null, null);
    }

    public InputRichMessage withBlocks(@Nullable List<InputRichBlock> blocks) {
        return new InputRichMessage(blocks, html, markdown, media, isRtl, skipEntityDetection);
    }

    public InputRichMessage withHtml(@Nullable String html) {
        return new InputRichMessage(blocks, html, markdown, media, isRtl, skipEntityDetection);
    }

    public InputRichMessage withMarkdown(@Nullable String markdown) {
        return new InputRichMessage(blocks, html, markdown, media, isRtl, skipEntityDetection);
    }

    public InputRichMessage withMedia(@Nullable List<InputRichMessageMedia> media) {
        return new InputRichMessage(blocks, html, markdown, media, isRtl, skipEntityDetection);
    }

    public InputRichMessage withIsRtl(@Nullable Boolean isRtl) {
        return new InputRichMessage(blocks, html, markdown, media, isRtl, skipEntityDetection);
    }

    public InputRichMessage withSkipEntityDetection(@Nullable Boolean skipEntityDetection) {
        return new InputRichMessage(blocks, html, markdown, media, isRtl, skipEntityDetection);
    }
}
