package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Discriminator values for InputRichBlock.
 */
public enum InputRichBlockType {
    ANCHOR("anchor"),
    ANIMATION("animation"),
    AUDIO("audio"),
    BLOCKQUOTE("blockquote"),
    BUTTONS("buttons"),
    COLLAGE("collage"),
    DETAILS("details"),
    DIVIDER("divider"),
    DOCUMENT("document"),
    EXPANDABLE_BLOCKQUOTE("expandable_blockquote"),
    FOOTER("footer"),
    HEADING("heading"),
    LIST("list"),
    MAP("map"),
    MATHEMATICAL_EXPRESSION("mathematical_expression"),
    PARAGRAPH("paragraph"),
    PHOTO("photo"),
    PRE("pre"),
    PULLQUOTE("pullquote"),
    SLIDESHOW("slideshow"),
    TABLE("table"),
    THINKING("thinking"),
    VIDEO("video"),
    VOICE_NOTE("voice_note"),
    /** A value unknown to this library version; {@link #value()} returns {@code null}. */
    UNKNOWN(null);

    private final String value;

    InputRichBlockType(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static InputRichBlockType fromValue(String value) {
        for (InputRichBlockType e : values()) {
            if (e.value != null && e.value.equals(value)) {
                return e;
            }
        }
        return UNKNOWN;
    }
}
