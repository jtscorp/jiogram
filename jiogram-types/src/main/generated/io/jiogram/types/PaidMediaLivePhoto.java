package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.LivePhoto;
import io.jiogram.types.PaidMediaType;
import java.util.Objects;

/**
 * The paid media is a live photo.
 *
 * @see <a href="https://core.telegram.org/bots/api#paidmedialivephoto">PaidMediaLivePhoto in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class PaidMediaLivePhoto implements PaidMedia {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final PaidMediaType type;

    @JsonProperty("live_photo")
    private final LivePhoto livePhoto;

    /**
     * Creates a new {@code PaidMediaLivePhoto} instance.
     *
     * @param type Type of the paid media, always 'live_photo'
     * @param livePhoto The photo
     */
    @JsonCreator
    public PaidMediaLivePhoto(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) PaidMediaType type,
            @JsonProperty("live_photo") LivePhoto livePhoto) {
        this.type = type;
        this.livePhoto = livePhoto;
    }

    public static PaidMediaLivePhoto of(LivePhoto livePhoto) {
        return new PaidMediaLivePhoto(PaidMediaType.LIVE_PHOTO, livePhoto);
    }

    /**
     * Type of the paid media, always 'live_photo'
     */
    public PaidMediaType type() {
        return type;
    }

    /**
     * The photo
     */
    public LivePhoto livePhoto() {
        return livePhoto;
    }

    public PaidMediaLivePhoto withLivePhoto(LivePhoto livePhoto) {
        return new PaidMediaLivePhoto(type, livePhoto);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaidMediaLivePhoto)) {
            return false;
        }
        PaidMediaLivePhoto that = (PaidMediaLivePhoto) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.livePhoto, that.livePhoto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.livePhoto);
    }

    @Override
    public String toString() {
        return "PaidMediaLivePhoto[type=" + this.type
                + ", livePhoto=" + this.livePhoto
                + "]";
    }
}
