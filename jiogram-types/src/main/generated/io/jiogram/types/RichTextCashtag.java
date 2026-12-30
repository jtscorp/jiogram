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
 * A cashtag.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextcashtag">RichTextCashtag in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextCashtag implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("cashtag")
    private final String cashtag;

    /**
     * Creates a new {@code RichTextCashtag} instance.
     *
     * @param type Type of the rich text, always 'cashtag'
     * @param text The text
     * @param cashtag The cashtag
     */
    @JsonCreator
    public RichTextCashtag(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("cashtag") String cashtag) {
        this.type = type;
        this.text = text;
        this.cashtag = cashtag;
    }

    public static RichTextCashtag of(RichText text, String cashtag) {
        return new RichTextCashtag(RichTextType.CASHTAG, text, cashtag);
    }

    /**
     * Type of the rich text, always 'cashtag'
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
     * The cashtag
     */
    public String cashtag() {
        return cashtag;
    }

    public RichTextCashtag withText(RichText text) {
        return new RichTextCashtag(type, text, cashtag);
    }

    public RichTextCashtag withCashtag(String cashtag) {
        return new RichTextCashtag(type, text, cashtag);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextCashtag)) {
            return false;
        }
        RichTextCashtag that = (RichTextCashtag) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.cashtag, that.cashtag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.cashtag);
    }

    @Override
    public String toString() {
        return "RichTextCashtag[type=" + this.type
                + ", text=" + this.text
                + ", cashtag=" + this.cashtag
                + "]";
    }
}
