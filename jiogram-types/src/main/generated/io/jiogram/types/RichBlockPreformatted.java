package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import io.jiogram.types.RichText;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A preformatted text block, corresponding to the nested HTML tags &lt;pre&gt; and &lt;code&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockpreformatted">RichBlockPreformatted in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockPreformatted implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("text")
    private final RichText text;

    @JsonProperty("language")
    private final @Nullable String language;

    /**
     * Creates a new {@code RichBlockPreformatted} instance.
     *
     * @param type Type of the block, always 'pre'
     * @param text Text of the block
     * @param language The programming language of the text
     */
    @JsonCreator
    public RichBlockPreformatted(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("text") RichText text,
            @JsonProperty("language") @Nullable String language) {
        this.type = type;
        this.text = text;
        this.language = language;
    }

    public static RichBlockPreformatted of(RichText text) {
        return new RichBlockPreformatted(RichBlockType.PRE, text, null);
    }

    /**
     * Type of the block, always 'pre'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Text of the block
     */
    public RichText text() {
        return text;
    }

    /**
     * The programming language of the text
     */
    public @Nullable String language() {
        return language;
    }

    public RichBlockPreformatted withText(RichText text) {
        return new RichBlockPreformatted(type, text, language);
    }

    public RichBlockPreformatted withLanguage(@Nullable String language) {
        return new RichBlockPreformatted(type, text, language);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockPreformatted)) {
            return false;
        }
        RichBlockPreformatted that = (RichBlockPreformatted) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.text, that.text)
                && Objects.equals(this.language, that.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.text, this.language);
    }

    @Override
    public String toString() {
        return "RichBlockPreformatted[type=" + this.type
                + ", text=" + this.text
                + ", language=" + this.language
                + "]";
    }
}
