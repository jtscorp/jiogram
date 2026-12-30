package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichText;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * Formatted date and time.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextdatetime">RichTextDateTime in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextDateTime implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("unix_time")
    private final long unixTime;

    @JsonProperty("date_time_format")
    private final String dateTimeFormat;

    /**
     * Creates a new {@code RichTextDateTime} instance.
     *
     * @param type Type of the rich text, always 'date_time'
     * @param text The text
     * @param unixTime The Unix time associated with the entity
     * @param dateTimeFormat The string that defines the formatting of the date and time. See
     *     date-time entity formatting for more details.
     */
    @JsonCreator
    public RichTextDateTime(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("unix_time") long unixTime,
            @JsonProperty("date_time_format") String dateTimeFormat) {
        this.type = type;
        this.text = text;
        this.unixTime = unixTime;
        this.dateTimeFormat = dateTimeFormat;
    }

    public static RichTextDateTime of(RichText text, long unixTime, String dateTimeFormat) {
        return new RichTextDateTime(RichTextType.DATE_TIME, text, unixTime, dateTimeFormat);
    }

    /**
     * Type of the rich text, always 'date_time'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The text
     */
    public RichText text() {
        return text;
    }

    /**
     * The Unix time associated with the entity
     */
    public long unixTime() {
        return unixTime;
    }

    /**
     * The string that defines the formatting of the date and time. See date-time entity formatting
     * for more details.
     */
    public String dateTimeFormat() {
        return dateTimeFormat;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextDateTime)) {
            return false;
        }
        RichTextDateTime that = (RichTextDateTime) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && this.unixTime == that.unixTime
                && Objects.equals(this.dateTimeFormat, that.dateTimeFormat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.unixTime, this.dateTimeFormat);
    }

    @Override
    public String toString() {
        return "RichTextDateTime[type=" + this.type
                + ", text=" + this.text
                + ", unixTime=" + this.unixTime
                + ", dateTimeFormat=" + this.dateTimeFormat
                + "]";
    }
}
