package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Objects;

/**
 * Represents an HTTP link.
 *
 * @see <a href="https://core.telegram.org/bots/api#link">Link in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class Link {

    @JsonProperty("url")
    private final String url;

    /**
     * Creates a new {@code Link} instance.
     *
     * @param url URL of the link
     */
    @JsonCreator
    public Link(
            @JsonProperty("url") String url) {
        this.url = url;
    }

    /**
     * URL of the link
     */
    public String url() {
        return url;
    }

    public Link withUrl(String url) {
        return new Link(url);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Link)) {
            return false;
        }
        Link that = (Link) o;
        return Objects.equals(this.url, that.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.url);
    }

    @Override
    public String toString() {
        return "Link[url=" + this.url
                + "]";
    }
}
