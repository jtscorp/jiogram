package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputPollMediaType;
import org.jspecify.annotations.Nullable;

/**
 * Represents a location to be sent.
 *
 * @param type Type of the media, must be location
 * @param latitude Latitude of the location
 * @param longitude Longitude of the location
 * @param horizontalAccuracy The radius of uncertainty for the location, measured in meters; 0-1500
 * @see <a href="https://core.telegram.org/bots/api#inputmedialocation">InputMediaLocation in the Bot API</a>
 */
public record InputMediaLocation(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPollMediaType type,
    @JsonProperty("latitude") double latitude,
    @JsonProperty("longitude") double longitude,
    @JsonProperty("horizontal_accuracy") @Nullable Double horizontalAccuracy
) implements InputPollMedia, InputPollOptionMedia {

    public static InputMediaLocation of(double latitude, double longitude) {
        return new InputMediaLocation(InputPollMediaType.LOCATION, latitude, longitude, null);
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
}
