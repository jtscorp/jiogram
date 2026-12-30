package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Discriminator values for InputPollOptionMedia.
 */
public enum InputPollOptionMediaType {
    ANIMATION("animation"),
    LINK("link"),
    LIVE_PHOTO("live_photo"),
    LOCATION("location"),
    PHOTO("photo"),
    STICKER("sticker"),
    VENUE("venue"),
    VIDEO("video"),
    /** A value unknown to this library version; {@link #value()} returns {@code null}. */
    UNKNOWN(null);

    private final String value;

    InputPollOptionMediaType(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static InputPollOptionMediaType fromValue(String value) {
        for (InputPollOptionMediaType e : values()) {
            if (e.value != null && e.value.equals(value)) {
                return e;
            }
        }
        return UNKNOWN;
    }
}
