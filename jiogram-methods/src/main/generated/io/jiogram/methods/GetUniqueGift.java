package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import io.jiogram.types.UniqueGift;

/**
 * Use this method to get information about a unique gift by its name. Returns a UniqueGift object
 * on success.
 *
 * @param name Unique name of the gift
 * @see <a href="https://core.telegram.org/bots/api#getuniquegift">getUniqueGift in the Bot API</a>
 */
public record GetUniqueGift(
    @JsonProperty("name") String name
) implements TelegramMethod<UniqueGift> {

    @Override
    public String apiMethod() {
        return "getUniqueGift";
    }

    @Override
    public String apiReturnType() {
        return "UniqueGift";
    }

    public GetUniqueGift withName(String name) {
        return new GetUniqueGift(name);
    }
}
