package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Discriminator values for RichText.
 */
public enum RichTextType {
    ANCHOR("anchor"),
    ANCHOR_LINK("anchor_link"),
    BANK_CARD_NUMBER("bank_card_number"),
    BOLD("bold"),
    BOT_COMMAND("bot_command"),
    BUTTON("button"),
    CASHTAG("cashtag"),
    CODE("code"),
    CUSTOM_EMOJI("custom_emoji"),
    DATE_TIME("date_time"),
    EMAIL_ADDRESS("email_address"),
    HASHTAG("hashtag"),
    ITALIC("italic"),
    MARKED("marked"),
    MATHEMATICAL_EXPRESSION("mathematical_expression"),
    MENTION("mention"),
    PHONE_NUMBER("phone_number"),
    REFERENCE("reference"),
    REFERENCE_LINK("reference_link"),
    SPOILER("spoiler"),
    STRIKETHROUGH("strikethrough"),
    SUBSCRIPT("subscript"),
    SUPERSCRIPT("superscript"),
    TEXT_MENTION("text_mention"),
    TON_ADDRESS("ton_address"),
    UNDERLINE("underline"),
    URL("url"),
    /** A value unknown to this library version; {@link #value()} returns {@code null}. */
    UNKNOWN(null);

    private final String value;

    RichTextType(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static RichTextType fromValue(String value) {
        for (RichTextType e : values()) {
            if (e.value != null && e.value.equals(value)) {
                return e;
            }
        }
        return UNKNOWN;
    }
}
