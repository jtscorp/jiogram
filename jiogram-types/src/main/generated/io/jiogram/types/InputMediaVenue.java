package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputPollMediaType;
import org.jspecify.annotations.Nullable;

/**
 * Represents a venue to be sent.
 *
 * @param type Type of the media, must be venue
 * @param latitude Latitude of the location
 * @param longitude Longitude of the location
 * @param title Name of the venue
 * @param address Address of the venue
 * @param foursquareId Foursquare identifier of the venue
 * @param foursquareType Foursquare type of the venue, if known. (For example,
 *     'arts_entertainment/default', 'arts_entertainment/aquarium' or 'food/icecream'.)
 * @param googlePlaceId Google Places identifier of the venue
 * @param googlePlaceType Google Places type of the venue. (See supported types.)
 * @see <a href="https://core.telegram.org/bots/api#inputmediavenue">InputMediaVenue in the Bot API</a>
 */
public record InputMediaVenue(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputPollMediaType type,
    @JsonProperty("latitude") double latitude,
    @JsonProperty("longitude") double longitude,
    @JsonProperty("title") String title,
    @JsonProperty("address") String address,
    @JsonProperty("foursquare_id") @Nullable String foursquareId,
    @JsonProperty("foursquare_type") @Nullable String foursquareType,
    @JsonProperty("google_place_id") @Nullable String googlePlaceId,
    @JsonProperty("google_place_type") @Nullable String googlePlaceType
) implements InputPollMedia, InputPollOptionMedia {

    public static InputMediaVenue of(double latitude, double longitude, String title, String address) {
        return new InputMediaVenue(InputPollMediaType.VENUE, latitude, longitude, title, address, null, null, null, null);
    }

    public InputMediaVenue withLatitude(double latitude) {
        return new InputMediaVenue(type, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType);
    }

    public InputMediaVenue withLongitude(double longitude) {
        return new InputMediaVenue(type, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType);
    }

    public InputMediaVenue withTitle(String title) {
        return new InputMediaVenue(type, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType);
    }

    public InputMediaVenue withAddress(String address) {
        return new InputMediaVenue(type, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType);
    }

    public InputMediaVenue withFoursquareId(@Nullable String foursquareId) {
        return new InputMediaVenue(type, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType);
    }

    public InputMediaVenue withFoursquareType(@Nullable String foursquareType) {
        return new InputMediaVenue(type, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType);
    }

    public InputMediaVenue withGooglePlaceId(@Nullable String googlePlaceId) {
        return new InputMediaVenue(type, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType);
    }

    public InputMediaVenue withGooglePlaceType(@Nullable String googlePlaceType) {
        return new InputMediaVenue(type, latitude, longitude, title, address, foursquareId, foursquareType, googlePlaceId, googlePlaceType);
    }
}
