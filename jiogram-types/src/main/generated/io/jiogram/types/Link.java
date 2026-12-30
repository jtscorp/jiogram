package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents an HTTP link.
 *
 * @param url URL of the link
 * @see <a href="https://core.telegram.org/bots/api#link">Link in the Bot API</a>
 */
public record Link(
    @JsonProperty("url") String url
) {

    public Link withUrl(String url) {
        return new Link(url);
    }
}
