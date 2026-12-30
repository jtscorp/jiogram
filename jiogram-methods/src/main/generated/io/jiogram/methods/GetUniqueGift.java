package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import io.jiogram.types.UniqueGift;
import java.util.Objects;

/**
 * Use this method to get information about a unique gift by its name. Returns a UniqueGift object
 * on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#getuniquegift">getUniqueGift in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class GetUniqueGift implements TelegramMethod<UniqueGift> {

    @JsonProperty("name")
    private final String name;

    /**
     * Creates a new {@code GetUniqueGift} instance.
     *
     * @param name Unique name of the gift
     */
    @JsonCreator
    public GetUniqueGift(
            @JsonProperty("name") String name) {
        this.name = name;
    }

    @Override
    public String apiMethod() {
        return "getUniqueGift";
    }

    @Override
    public String apiReturnType() {
        return "UniqueGift";
    }

    /**
     * Unique name of the gift
     */
    public String name() {
        return name;
    }

    public GetUniqueGift withName(String name) {
        return new GetUniqueGift(name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetUniqueGift)) {
            return false;
        }
        GetUniqueGift that = (GetUniqueGift) o;
        return Objects.equals(this.name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }

    @Override
    public String toString() {
        return "GetUniqueGift[name=" + this.name
                + "]";
    }
}
