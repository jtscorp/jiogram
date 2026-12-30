package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import io.jiogram.types.Location;
import io.jiogram.types.RichBlockCaption;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a map, corresponding to the custom HTML tag &lt;tg-map&gt;. The map's width and
 * height must not exceed 10000 in total. The width and height ratio must be at most 20.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockmap">InputRichBlockMap in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockMap implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("location")
    private final Location location;

    @JsonProperty("zoom")
    private final @Nullable Long zoom;

    @JsonProperty("width")
    private final @Nullable Long width;

    @JsonProperty("height")
    private final @Nullable Long height;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code InputRichBlockMap} instance.
     *
     * @param type Type of the block, always 'map'
     * @param location Location of the center of the map
     * @param zoom Map zoom level; 0-24
     * @param width Map width; 0-10000
     * @param height Map height; 0-10000
     * @param caption Caption of the block
     */
    @JsonCreator
    public InputRichBlockMap(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("location") Location location,
            @JsonProperty("zoom") @Nullable Long zoom,
            @JsonProperty("width") @Nullable Long width,
            @JsonProperty("height") @Nullable Long height,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.location = location;
        this.zoom = zoom;
        this.width = width;
        this.height = height;
        this.caption = caption;
    }

    public static InputRichBlockMap of(Location location) {
        return new InputRichBlockMap(InputRichBlockType.MAP, location, null, null, null, null);
    }

    /**
     * Type of the block, always 'map'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * Location of the center of the map
     */
    public Location location() {
        return location;
    }

    /**
     * Map zoom level; 0-24
     */
    public @Nullable Long zoom() {
        return zoom;
    }

    /**
     * Map width; 0-10000
     */
    public @Nullable Long width() {
        return width;
    }

    /**
     * Map height; 0-10000
     */
    public @Nullable Long height() {
        return height;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockMap)) {
            return false;
        }
        InputRichBlockMap that = (InputRichBlockMap) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.location, that.location)
                && Objects.equals(this.zoom, that.zoom)
                && Objects.equals(this.width, that.width)
                && Objects.equals(this.height, that.height)
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.location, this.zoom, this.width, this.height, this.caption);
    }

    @Override
    public String toString() {
        return "InputRichBlockMap[type=" + this.type
                + ", location=" + this.location
                + ", zoom=" + this.zoom
                + ", width=" + this.width
                + ", height=" + this.height
                + ", caption=" + this.caption
                + "]";
    }
}
