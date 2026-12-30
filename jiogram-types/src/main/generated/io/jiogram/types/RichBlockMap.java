package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Location;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import org.jspecify.annotations.Nullable;

/**
 * A block with a map, corresponding to the custom HTML tag &lt;tg-map&gt;.
 *
 * @param type Type of the block, always 'map'
 * @param location Location of the center of the map
 * @param zoom Map zoom level
 * @param width Expected width of the map
 * @param height Expected height of the map
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#richblockmap">RichBlockMap in the Bot API</a>
 */
public record RichBlockMap(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("location") Location location,
    @JsonProperty("zoom") long zoom,
    @JsonProperty("width") long width,
    @JsonProperty("height") long height,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements RichBlock {

    public static RichBlockMap of(Location location, long zoom, long width, long height) {
        return new RichBlockMap(RichBlockType.MAP, location, zoom, width, height, null);
    }

    public RichBlockMap withLocation(Location location) {
        return new RichBlockMap(type, location, zoom, width, height, caption);
    }

    public RichBlockMap withZoom(long zoom) {
        return new RichBlockMap(type, location, zoom, width, height, caption);
    }

    public RichBlockMap withWidth(long width) {
        return new RichBlockMap(type, location, zoom, width, height, caption);
    }

    public RichBlockMap withHeight(long height) {
        return new RichBlockMap(type, location, zoom, width, height, caption);
    }

    public RichBlockMap withCaption(@Nullable RichBlockCaption caption) {
        return new RichBlockMap(type, location, zoom, width, height, caption);
    }
}
