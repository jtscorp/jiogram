package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Location;
import io.jiogram.types.RichBlockCaption;
import io.jiogram.types.RichBlockType;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * A block with a map, corresponding to the custom HTML tag &lt;tg-map&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockmap">RichBlockMap in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockMap implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("location")
    private final Location location;

    @JsonProperty("zoom")
    private final long zoom;

    @JsonProperty("width")
    private final long width;

    @JsonProperty("height")
    private final long height;

    @JsonProperty("caption")
    private final @Nullable RichBlockCaption caption;

    /**
     * Creates a new {@code RichBlockMap} instance.
     *
     * @param type Type of the block, always 'map'
     * @param location Location of the center of the map
     * @param zoom Map zoom level
     * @param width Expected width of the map
     * @param height Expected height of the map
     * @param caption Caption of the block
     */
    @JsonCreator
    public RichBlockMap(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("location") Location location,
            @JsonProperty("zoom") long zoom,
            @JsonProperty("width") long width,
            @JsonProperty("height") long height,
            @JsonProperty("caption") @Nullable RichBlockCaption caption) {
        this.type = type;
        this.location = location;
        this.zoom = zoom;
        this.width = width;
        this.height = height;
        this.caption = caption;
    }

    public static RichBlockMap of(Location location, long zoom, long width, long height) {
        return new RichBlockMap(RichBlockType.MAP, location, zoom, width, height, null);
    }

    /**
     * Type of the block, always 'map'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * Location of the center of the map
     */
    public Location location() {
        return location;
    }

    /**
     * Map zoom level
     */
    public long zoom() {
        return zoom;
    }

    /**
     * Expected width of the map
     */
    public long width() {
        return width;
    }

    /**
     * Expected height of the map
     */
    public long height() {
        return height;
    }

    /**
     * Caption of the block
     */
    public @Nullable RichBlockCaption caption() {
        return caption;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockMap)) {
            return false;
        }
        RichBlockMap that = (RichBlockMap) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.location, that.location)
                && this.zoom == that.zoom
                && this.width == that.width
                && this.height == that.height
                && Objects.equals(this.caption, that.caption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.location, this.zoom, this.width, this.height, this.caption);
    }

    @Override
    public String toString() {
        return "RichBlockMap[type=" + this.type
                + ", location=" + this.location
                + ", zoom=" + this.zoom
                + ", width=" + this.width
                + ", height=" + this.height
                + ", caption=" + this.caption
                + "]";
    }
}
