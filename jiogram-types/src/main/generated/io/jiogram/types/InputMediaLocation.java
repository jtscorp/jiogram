package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputPollMediaType;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * Represents a location to be sent.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputmedialocation">InputMediaLocation in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputMediaLocation implements InputPollMedia, InputPollOptionMedia {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputPollMediaType type;

    @JsonProperty("latitude")
    private final double latitude;

    @JsonProperty("longitude")
    private final double longitude;

    @JsonProperty("horizontal_accuracy")
    private final @Nullable Double horizontalAccuracy;

    /**
     * Creates a new {@code InputMediaLocation} instance.
     *
     * @param type Type of the media, must be location
     * @param latitude Latitude of the location
     * @param longitude Longitude of the location
     * @param horizontalAccuracy The radius of uncertainty for the location, measured in meters;
     *     0-1500
     */
    @JsonCreator
    public InputMediaLocation(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPollMediaType type,
            @JsonProperty("latitude") double latitude,
            @JsonProperty("longitude") double longitude,
            @JsonProperty("horizontal_accuracy") @Nullable Double horizontalAccuracy) {
        this.type = type;
        this.latitude = latitude;
        this.longitude = longitude;
        this.horizontalAccuracy = horizontalAccuracy;
    }

    public static InputMediaLocation of(double latitude, double longitude) {
        return new InputMediaLocation(InputPollMediaType.LOCATION, latitude, longitude, null);
    }

    /**
     * Type of the media, must be location
     */
    public InputPollMediaType type() {
        return type;
    }

    /**
     * Latitude of the location
     */
    public double latitude() {
        return latitude;
    }

    /**
     * Longitude of the location
     */
    public double longitude() {
        return longitude;
    }

    /**
     * The radius of uncertainty for the location, measured in meters; 0-1500
     */
    public @Nullable Double horizontalAccuracy() {
        return horizontalAccuracy;
    }

    public InputMediaLocation withLatitude(double latitude) {
        return new InputMediaLocation(type, latitude, longitude, horizontalAccuracy);
    }

    public InputMediaLocation withLongitude(double longitude) {
        return new InputMediaLocation(type, latitude, longitude, horizontalAccuracy);
    }

    public InputMediaLocation withHorizontalAccuracy(@Nullable Double horizontalAccuracy) {
        return new InputMediaLocation(type, latitude, longitude, horizontalAccuracy);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputMediaLocation)) {
            return false;
        }
        InputMediaLocation that = (InputMediaLocation) o;
        return Objects.equals(this.type, that.type)
                && Double.compare(this.latitude, that.latitude) == 0
                && Double.compare(this.longitude, that.longitude) == 0
                && Objects.equals(this.horizontalAccuracy, that.horizontalAccuracy);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.latitude, this.longitude, this.horizontalAccuracy);
    }

    @Override
    public String toString() {
        return "InputMediaLocation[type=" + this.type
                + ", latitude=" + this.latitude
                + ", longitude=" + this.longitude
                + ", horizontalAccuracy=" + this.horizontalAccuracy
                + "]";
    }
}
