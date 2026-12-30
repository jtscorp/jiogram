package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichText;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Caption of a rich formatted block.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockcaption">RichBlockCaption in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockCaption {

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("credit")
    private final @Nullable RichText credit;

    /**
     * Creates a new {@code RichBlockCaption} instance.
     *
     * @param text Block caption
     * @param credit Block credit which corresponds to the HTML tag &lt;cite&gt;
     */
    @JsonCreator
    public RichBlockCaption(
            @JsonProperty("text") RichText text,
            @JsonProperty("credit") @Nullable RichText credit) {
        this.text = text;
        this.credit = credit;
    }

    public static RichBlockCaption of(RichText text) {
        return new RichBlockCaption(text, null);
    }

    /**
     * Block caption
     */
    public RichText text() {
        return text;
    }

    /**
     * Block credit which corresponds to the HTML tag &lt;cite&gt;
     */
    public @Nullable RichText credit() {
        return credit;
    }

    public RichBlockCaption withText(RichText text) {
        return new RichBlockCaption(text, credit);
    }

    public RichBlockCaption withCredit(@Nullable RichText credit) {
        return new RichBlockCaption(text, credit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockCaption)) {
            return false;
        }
        RichBlockCaption that = (RichBlockCaption) o;
        return Objects.equals(this.text, that.text)
                && Objects.equals(this.credit, that.credit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.credit);
    }

    @Override
    public String toString() {
        return "RichBlockCaption[text=" + this.text
                + ", credit=" + this.credit
                + "]";
    }
}
