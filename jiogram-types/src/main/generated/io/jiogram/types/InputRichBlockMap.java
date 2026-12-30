package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.Location;
import io.jiogram.types.RichBlockCaption;
import org.jspecify.annotations.Nullable;

/**
 * A block with a map, corresponding to the custom HTML tag &lt;tg-map&gt;. The map's width and
 * height must not exceed 10000 in total. The width and height ratio must be at most 20.
 *
 * @param type Type of the block, always 'map'
 * @param location Location of the center of the map
 * @param zoom Map zoom level; 0-24
 * @param width Map width; 0-10000
 * @param height Map height; 0-10000
 * @param caption Caption of the block
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockmap">InputRichBlockMap in the Bot API</a>
 */
public record InputRichBlockMap(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("location") Location location,
    @JsonProperty("zoom") @Nullable Long zoom,
    @JsonProperty("width") @Nullable Long width,
    @JsonProperty("height") @Nullable Long height,
    @JsonProperty("caption") @Nullable RichBlockCaption caption
) implements InputRichBlock {

    public static InputRichBlockMap of(Location location) {
        return new InputRichBlockMap(InputRichBlockType.MAP, location, null, null, null, null);
    }

    public InputRichBlockMap withLocation(Location location) {
        return new InputRichBlockMap(type, location, zoom, width, height, caption);
    }

    public InputRichBlockMap withZoom(@Nullable Long zoom) {
        return new InputRichBlockMap(type, location, zoom, width, height, caption);
    }

    public InputRichBlockMap withWidth(@Nullable Long width) {
        return new InputRichBlockMap(type, location, zoom, width, height, caption);
    }

    public InputRichBlockMap withHeight(@Nullable Long height) {
        return new InputRichBlockMap(type, location, zoom, width, height, caption);
    }

    public InputRichBlockMap withCaption(@Nullable RichBlockCaption caption) {
        return new InputRichBlockMap(type, location, zoom, width, height, caption);
    }
}
