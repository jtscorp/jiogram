package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Animation;
import io.jiogram.types.Audio;
import io.jiogram.types.Document;
import io.jiogram.types.Link;
import io.jiogram.types.LivePhoto;
import io.jiogram.types.Location;
import io.jiogram.types.PhotoSize;
import io.jiogram.types.Sticker;
import io.jiogram.types.Venue;
import io.jiogram.types.Video;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * At most one of the optional fields can be present in any given object.
 *
 * @param animation Media is an animation, information about the animation
 * @param audio Media is an audio file, information about the file; currently, can't be received in
 *     a poll option
 * @param document Media is a general file, information about the file; currently, can't be received
 *     in a poll option
 * @param link The HTTP link attached to the poll option
 * @param livePhoto Media is a live photo, information about the live photo
 * @param location Media is a shared location, information about the location
 * @param photo Media is a photo, available sizes of the photo
 * @param sticker Media is a sticker, information about the sticker; currently, for poll options
 *     only
 * @param venue Media is a venue, information about the venue
 * @param video Media is a video, information about the video
 * @see <a href="https://core.telegram.org/bots/api#pollmedia">PollMedia in the Bot API</a>
 */
public record PollMedia(
    @JsonProperty("animation") @Nullable Animation animation,
    @JsonProperty("audio") @Nullable Audio audio,
    @JsonProperty("document") @Nullable Document document,
    @JsonProperty("link") @Nullable Link link,
    @JsonProperty("live_photo") @Nullable LivePhoto livePhoto,
    @JsonProperty("location") @Nullable Location location,
    @JsonProperty("photo") @Nullable List<PhotoSize> photo,
    @JsonProperty("sticker") @Nullable Sticker sticker,
    @JsonProperty("venue") @Nullable Venue venue,
    @JsonProperty("video") @Nullable Video video
) {

    public static PollMedia of() {
        return new PollMedia(null, null, null, null, null, null, null, null, null, null);
    }

    public PollMedia withAnimation(@Nullable Animation animation) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withAudio(@Nullable Audio audio) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withDocument(@Nullable Document document) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withLink(@Nullable Link link) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withLivePhoto(@Nullable LivePhoto livePhoto) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withLocation(@Nullable Location location) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withPhoto(@Nullable List<PhotoSize> photo) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withSticker(@Nullable Sticker sticker) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withVenue(@Nullable Venue venue) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }

    public PollMedia withVideo(@Nullable Video video) {
        return new PollMedia(animation, audio, document, link, livePhoto, location, photo, sticker, venue, video);
    }
}
