package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Discriminator values for InputPollMedia.
 */
public enum InputPollMediaType {
    ANIMATION("animation"),
    AUDIO("audio"),
    DOCUMENT("document"),
    LIVE_PHOTO("live_photo"),
    LOCATION("location"),
    PHOTO("photo"),
    VENUE("venue"),
    VIDEO("video"),
    /** A value unknown to this library version; {@link #value()} returns {@code null}. */
    UNKNOWN(null);

    private final String value;

    InputPollMediaType(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static InputPollMediaType fromValue(String value) {
        for (InputPollMediaType e : values()) {
            if (e.value != null && e.value.equals(value)) {
                return e;
            }
        }
        return UNKNOWN;
    }
}
