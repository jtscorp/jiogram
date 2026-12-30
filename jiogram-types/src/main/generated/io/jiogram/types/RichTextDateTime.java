package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;

/**
 * Formatted date and time.
 *
 * @param type Type of the rich text, always 'date_time'
 * @param text The text
 * @param unixTime The Unix time associated with the entity
 * @param dateTimeFormat The string that defines the formatting of the date and time. See date-time
 *     entity formatting for more details.
 * @see <a href="https://core.telegram.org/bots/api#richtextdatetime">RichTextDateTime in the Bot API</a>
 */
@JsonDeserialize
public record RichTextDateTime(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("text") RichText text,
    @JsonProperty("unix_time") long unixTime,
    @JsonProperty("date_time_format") String dateTimeFormat
) implements RichText {

    public static RichTextDateTime of(RichText text, long unixTime, String dateTimeFormat) {
        return new RichTextDateTime(RichTextType.DATE_TIME, text, unixTime, dateTimeFormat);
    }

    public RichTextDateTime withText(RichText text) {
        return new RichTextDateTime(type, text, unixTime, dateTimeFormat);
    }

    public RichTextDateTime withUnixTime(long unixTime) {
        return new RichTextDateTime(type, text, unixTime, dateTimeFormat);
    }

    public RichTextDateTime withDateTimeFormat(String dateTimeFormat) {
        return new RichTextDateTime(type, text, unixTime, dateTimeFormat);
    }
}
