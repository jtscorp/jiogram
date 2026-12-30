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
 * A text with a link.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtexturl">RichTextUrl in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextUrl implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("url")
    private final String url;

    /**
     * Creates a new {@code RichTextUrl} instance.
     *
     * @param type Type of the rich text, always 'url'
     * @param text The text
     * @param url URL of the link
     */
    @JsonCreator
    public RichTextUrl(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("url") String url) {
        this.type = type;
        this.text = text;
        this.url = url;
    }

    public static RichTextUrl of(RichText text, String url) {
        return new RichTextUrl(RichTextType.URL, text, url);
    }

    /**
     * Type of the rich text, always 'url'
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
     * URL of the link
     */
    public String url() {
        return url;
    }

    public RichTextUrl withText(RichText text) {
        return new RichTextUrl(type, text, url);
    }

    public RichTextUrl withUrl(String url) {
        return new RichTextUrl(type, text, url);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextUrl)) {
            return false;
        }
        RichTextUrl that = (RichTextUrl) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.url, that.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.url);
    }

    @Override
    public String toString() {
        return "RichTextUrl[type=" + this.type
                + ", text=" + this.text
                + ", url=" + this.url
                + "]";
    }
}
