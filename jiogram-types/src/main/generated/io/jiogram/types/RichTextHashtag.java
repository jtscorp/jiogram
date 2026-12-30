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
 * A hashtag.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtexthashtag">RichTextHashtag in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextHashtag implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("hashtag")
    private final String hashtag;

    /**
     * Creates a new {@code RichTextHashtag} instance.
     *
     * @param type Type of the rich text, always 'hashtag'
     * @param text The text
     * @param hashtag The hashtag
     */
    @JsonCreator
    public RichTextHashtag(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("hashtag") String hashtag) {
        this.type = type;
        this.text = text;
        this.hashtag = hashtag;
    }

    public static RichTextHashtag of(RichText text, String hashtag) {
        return new RichTextHashtag(RichTextType.HASHTAG, text, hashtag);
    }

    /**
     * Type of the rich text, always 'hashtag'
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
     * The hashtag
     */
    public String hashtag() {
        return hashtag;
    }

    public RichTextHashtag withText(RichText text) {
        return new RichTextHashtag(type, text, hashtag);
    }

    public RichTextHashtag withHashtag(String hashtag) {
        return new RichTextHashtag(type, text, hashtag);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextHashtag)) {
            return false;
        }
        RichTextHashtag that = (RichTextHashtag) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.hashtag, that.hashtag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.hashtag);
    }

    @Override
    public String toString() {
        return "RichTextHashtag[type=" + this.type
                + ", text=" + this.text
                + ", hashtag=" + this.hashtag
                + "]";
    }
}
