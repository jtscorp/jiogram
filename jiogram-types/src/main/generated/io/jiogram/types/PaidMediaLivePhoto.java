package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.LivePhoto;
import io.jiogram.types.PaidMediaType;

/**
 * The paid media is a live photo.
 *
 * @param type Type of the paid media, always 'live_photo'
 * @param livePhoto The photo
 * @see <a href="https://core.telegram.org/bots/api#paidmedialivephoto">PaidMediaLivePhoto in the Bot API</a>
 */
public record PaidMediaLivePhoto(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) PaidMediaType type,
    @JsonProperty("live_photo") LivePhoto livePhoto
) implements PaidMedia {

    public static PaidMediaLivePhoto of(LivePhoto livePhoto) {
        return new PaidMediaLivePhoto(PaidMediaType.LIVE_PHOTO, livePhoto);
    }

    public PaidMediaLivePhoto withLivePhoto(LivePhoto livePhoto) {
        return new PaidMediaLivePhoto(type, livePhoto);
    }
}
