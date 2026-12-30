package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * This object represents a block in a rich formatted message to be sent. Currently, it can be any
 * of the following types:
 * <br>- InputRichBlockParagraph
 * <br>- InputRichBlockSectionHeading
 * <br>- InputRichBlockPreformatted
 * <br>- InputRichBlockFooter
 * <br>- InputRichBlockDivider
 * <br>- InputRichBlockMathematicalExpression
 * <br>- InputRichBlockAnchor
 * <br>- InputRichBlockList
 * <br>- InputRichBlockBlockQuotation
 * <br>- InputRichBlockExpandableBlockQuotation
 * <br>- InputRichBlockPullQuotation
 * <br>- InputRichBlockCollage
 * <br>- InputRichBlockSlideshow
 * <br>- InputRichBlockTable
 * <br>- InputRichBlockDetails
 * <br>- InputRichBlockMap
 * <br>- InputRichBlockButtons
 * <br>- InputRichBlockAnimation
 * <br>- InputRichBlockAudio
 * <br>- InputRichBlockDocument
 * <br>- InputRichBlockPhoto
 * <br>- InputRichBlockVideo
 * <br>- InputRichBlockVoiceNote
 * <br>- InputRichBlockThinking
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblock">InputRichBlock in the Bot API</a>
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", visible = true, defaultImpl = InputRichBlockUnknown.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = InputRichBlockAnchor.class, name = "anchor"),
    @JsonSubTypes.Type(value = InputRichBlockAnimation.class, name = "animation"),
    @JsonSubTypes.Type(value = InputRichBlockAudio.class, name = "audio"),
    @JsonSubTypes.Type(value = InputRichBlockBlockQuotation.class, name = "blockquote"),
    @JsonSubTypes.Type(value = InputRichBlockButtons.class, name = "buttons"),
    @JsonSubTypes.Type(value = InputRichBlockCollage.class, name = "collage"),
    @JsonSubTypes.Type(value = InputRichBlockDetails.class, name = "details"),
    @JsonSubTypes.Type(value = InputRichBlockDivider.class, name = "divider"),
    @JsonSubTypes.Type(value = InputRichBlockDocument.class, name = "document"),
    @JsonSubTypes.Type(value = InputRichBlockExpandableBlockQuotation.class, name = "expandable_blockquote"),
    @JsonSubTypes.Type(value = InputRichBlockFooter.class, name = "footer"),
    @JsonSubTypes.Type(value = InputRichBlockSectionHeading.class, name = "heading"),
    @JsonSubTypes.Type(value = InputRichBlockList.class, name = "list"),
    @JsonSubTypes.Type(value = InputRichBlockMap.class, name = "map"),
    @JsonSubTypes.Type(value = InputRichBlockMathematicalExpression.class, name = "mathematical_expression"),
    @JsonSubTypes.Type(value = InputRichBlockParagraph.class, name = "paragraph"),
    @JsonSubTypes.Type(value = InputRichBlockPhoto.class, name = "photo"),
    @JsonSubTypes.Type(value = InputRichBlockPreformatted.class, name = "pre"),
    @JsonSubTypes.Type(value = InputRichBlockPullQuotation.class, name = "pullquote"),
    @JsonSubTypes.Type(value = InputRichBlockSlideshow.class, name = "slideshow"),
    @JsonSubTypes.Type(value = InputRichBlockTable.class, name = "table"),
    @JsonSubTypes.Type(value = InputRichBlockThinking.class, name = "thinking"),
    @JsonSubTypes.Type(value = InputRichBlockVideo.class, name = "video"),
    @JsonSubTypes.Type(value = InputRichBlockVoiceNote.class, name = "voice_note")
})
public sealed interface InputRichBlock permits InputRichBlockAnchor, InputRichBlockAnimation, InputRichBlockAudio, InputRichBlockBlockQuotation, InputRichBlockButtons, InputRichBlockCollage, InputRichBlockDetails, InputRichBlockDivider, InputRichBlockDocument, InputRichBlockExpandableBlockQuotation, InputRichBlockFooter, InputRichBlockSectionHeading, InputRichBlockList, InputRichBlockMap, InputRichBlockMathematicalExpression, InputRichBlockParagraph, InputRichBlockPhoto, InputRichBlockPreformatted, InputRichBlockPullQuotation, InputRichBlockSlideshow, InputRichBlockTable, InputRichBlockThinking, InputRichBlockVideo, InputRichBlockVoiceNote, InputRichBlockUnknown {}
