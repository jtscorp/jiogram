package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * This object represents a block in a rich formatted message. Currently, it can be any of the
 * following types:
 * <br>- RichBlockParagraph
 * <br>- RichBlockSectionHeading
 * <br>- RichBlockPreformatted
 * <br>- RichBlockFooter
 * <br>- RichBlockDivider
 * <br>- RichBlockMathematicalExpression
 * <br>- RichBlockAnchor
 * <br>- RichBlockList
 * <br>- RichBlockBlockQuotation
 * <br>- RichBlockExpandableBlockQuotation
 * <br>- RichBlockPullQuotation
 * <br>- RichBlockCollage
 * <br>- RichBlockSlideshow
 * <br>- RichBlockTable
 * <br>- RichBlockDetails
 * <br>- RichBlockMap
 * <br>- RichBlockButtons
 * <br>- RichBlockAnimation
 * <br>- RichBlockAudio
 * <br>- RichBlockDocument
 * <br>- RichBlockPhoto
 * <br>- RichBlockVideo
 * <br>- RichBlockVoiceNote
 * <br>- RichBlockThinking
 *
 * @see <a href="https://core.telegram.org/bots/api#richblock">RichBlock in the Bot API</a>
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", visible = true, defaultImpl = RichBlockUnknown.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = RichBlockAnchor.class, name = "anchor"),
    @JsonSubTypes.Type(value = RichBlockAnimation.class, name = "animation"),
    @JsonSubTypes.Type(value = RichBlockAudio.class, name = "audio"),
    @JsonSubTypes.Type(value = RichBlockBlockQuotation.class, name = "blockquote"),
    @JsonSubTypes.Type(value = RichBlockButtons.class, name = "buttons"),
    @JsonSubTypes.Type(value = RichBlockCollage.class, name = "collage"),
    @JsonSubTypes.Type(value = RichBlockDetails.class, name = "details"),
    @JsonSubTypes.Type(value = RichBlockDivider.class, name = "divider"),
    @JsonSubTypes.Type(value = RichBlockDocument.class, name = "document"),
    @JsonSubTypes.Type(value = RichBlockExpandableBlockQuotation.class, name = "expandable_blockquote"),
    @JsonSubTypes.Type(value = RichBlockFooter.class, name = "footer"),
    @JsonSubTypes.Type(value = RichBlockSectionHeading.class, name = "heading"),
    @JsonSubTypes.Type(value = RichBlockList.class, name = "list"),
    @JsonSubTypes.Type(value = RichBlockMap.class, name = "map"),
    @JsonSubTypes.Type(value = RichBlockMathematicalExpression.class, name = "mathematical_expression"),
    @JsonSubTypes.Type(value = RichBlockParagraph.class, name = "paragraph"),
    @JsonSubTypes.Type(value = RichBlockPhoto.class, name = "photo"),
    @JsonSubTypes.Type(value = RichBlockPreformatted.class, name = "pre"),
    @JsonSubTypes.Type(value = RichBlockPullQuotation.class, name = "pullquote"),
    @JsonSubTypes.Type(value = RichBlockSlideshow.class, name = "slideshow"),
    @JsonSubTypes.Type(value = RichBlockTable.class, name = "table"),
    @JsonSubTypes.Type(value = RichBlockThinking.class, name = "thinking"),
    @JsonSubTypes.Type(value = RichBlockVideo.class, name = "video"),
    @JsonSubTypes.Type(value = RichBlockVoiceNote.class, name = "voice_note")
})
public sealed interface RichBlock permits RichBlockAnchor, RichBlockAnimation, RichBlockAudio, RichBlockBlockQuotation, RichBlockButtons, RichBlockCollage, RichBlockDetails, RichBlockDivider, RichBlockDocument, RichBlockExpandableBlockQuotation, RichBlockFooter, RichBlockSectionHeading, RichBlockList, RichBlockMap, RichBlockMathematicalExpression, RichBlockParagraph, RichBlockPhoto, RichBlockPreformatted, RichBlockPullQuotation, RichBlockSlideshow, RichBlockTable, RichBlockThinking, RichBlockVideo, RichBlockVoiceNote, RichBlockUnknown {}
