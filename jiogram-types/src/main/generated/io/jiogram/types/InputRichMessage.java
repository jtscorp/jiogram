package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlock;
import io.jiogram.types.InputRichMessageMedia;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Describes a rich message to be sent. Exactly one of the fields html, markdown, or blocks must be
 * used.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichmessage">InputRichMessage in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichMessage {

    @JsonProperty("blocks")
    private final @Nullable List<InputRichBlock> blocks;

    @JsonProperty("html")
    private final @Nullable String html;

    @JsonProperty("markdown")
    private final @Nullable String markdown;

    @JsonProperty("media")
    private final @Nullable List<InputRichMessageMedia> media;

    @JsonProperty("is_rtl")
    private final @Nullable Boolean isRtl;

    @JsonProperty("skip_entity_detection")
    private final @Nullable Boolean skipEntityDetection;

    /**
     * Creates a new {@code InputRichMessage} instance.
     *
     * @param blocks Content of the rich message to send described as a list of blocks
     * @param html Content of the rich message to send described using HTML formatting. See rich
     *     message formatting options for more details. Use media field to specify the media used in
     *     the message.
     * @param markdown Content of the rich message to send described using Markdown formatting. See
     *     rich message formatting options for more details. Use media field to specify the media
     *     used in the message.
     * @param media List of media that are specified in the markdown or html fields using
     *     tg://photo?id=, tg://video?id=, tg://document?id=, and tg://audio?id= links
     * @param isRtl Pass True if the rich message must be shown right-to-left
     * @param skipEntityDetection Pass True to skip automatic detection of entities (e.g., URLs,
     *     email addresses, username mentions, hashtags, cashtags, bot commands, or phone numbers)
     *     in the text
     */
    @JsonCreator
    public InputRichMessage(
            @JsonProperty("blocks") @Nullable List<InputRichBlock> blocks,
            @JsonProperty("html") @Nullable String html,
            @JsonProperty("markdown") @Nullable String markdown,
            @JsonProperty("media") @Nullable List<InputRichMessageMedia> media,
            @JsonProperty("is_rtl") @Nullable Boolean isRtl,
            @JsonProperty("skip_entity_detection") @Nullable Boolean skipEntityDetection) {
        this.blocks = blocks;
        this.html = html;
        this.markdown = markdown;
        this.media = media;
        this.isRtl = isRtl;
        this.skipEntityDetection = skipEntityDetection;
    }

    public static InputRichMessage of() {
        return new InputRichMessage(null, null, null, null, null, null);
    }

    /**
     * Content of the rich message to send described as a list of blocks
     */
    public @Nullable List<InputRichBlock> blocks() {
        return blocks;
    }

    /**
     * Content of the rich message to send described using HTML formatting. See rich message
     * formatting options for more details. Use media field to specify the media used in the
     * message.
     */
    public @Nullable String html() {
        return html;
    }

    /**
     * Content of the rich message to send described using Markdown formatting. See rich message
     * formatting options for more details. Use media field to specify the media used in the
     * message.
     */
    public @Nullable String markdown() {
        return markdown;
    }

    /**
     * List of media that are specified in the markdown or html fields using tg://photo?id=,
     * tg://video?id=, tg://document?id=, and tg://audio?id= links
     */
    public @Nullable List<InputRichMessageMedia> media() {
        return media;
    }

    /**
     * Pass True if the rich message must be shown right-to-left
     */
    public @Nullable Boolean isRtl() {
        return isRtl;
    }

    /**
     * Pass True to skip automatic detection of entities (e.g., URLs, email addresses, username
     * mentions, hashtags, cashtags, bot commands, or phone numbers) in the text
     */
    public @Nullable Boolean skipEntityDetection() {
        return skipEntityDetection;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichMessage)) {
            return false;
        }
        InputRichMessage that = (InputRichMessage) o;
        return Objects.equals(this.blocks, that.blocks)
                && Objects.equals(this.html, that.html)
                && Objects.equals(this.markdown, that.markdown)
                && Objects.equals(this.media, that.media)
                && Objects.equals(this.isRtl, that.isRtl)
                && Objects.equals(this.skipEntityDetection, that.skipEntityDetection);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.blocks, this.html, this.markdown, this.media, this.isRtl, this.skipEntityDetection);
    }

    @Override
    public String toString() {
        return "InputRichMessage[blocks=" + this.blocks
                + ", html=" + this.html
                + ", markdown=" + this.markdown
                + ", media=" + this.media
                + ", isRtl=" + this.isRtl
                + ", skipEntityDetection=" + this.skipEntityDetection
                + "]";
    }
}
