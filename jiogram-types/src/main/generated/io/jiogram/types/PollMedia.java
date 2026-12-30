package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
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
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * At most one of the optional fields can be present in any given object.
 *
 * @see <a href="https://core.telegram.org/bots/api#pollmedia">PollMedia in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class PollMedia {

    @JsonProperty("animation")
    private final @Nullable Animation animation;

    @JsonProperty("audio")
    private final @Nullable Audio audio;

    @JsonProperty("document")
    private final @Nullable Document document;

    @JsonProperty("link")
    private final @Nullable Link link;

    @JsonProperty("live_photo")
    private final @Nullable LivePhoto livePhoto;

    @JsonProperty("location")
    private final @Nullable Location location;

    @JsonProperty("photo")
    private final @Nullable List<PhotoSize> photo;

    @JsonProperty("sticker")
    private final @Nullable Sticker sticker;

    @JsonProperty("venue")
    private final @Nullable Venue venue;

    @JsonProperty("video")
    private final @Nullable Video video;

    /**
     * Creates a new {@code PollMedia} instance.
     *
     * @param animation Media is an animation, information about the animation
     * @param audio Media is an audio file, information about the file; currently, can't be received
     *     in a poll option
     * @param document Media is a general file, information about the file; currently, can't be
     *     received in a poll option
     * @param link The HTTP link attached to the poll option
     * @param livePhoto Media is a live photo, information about the live photo
     * @param location Media is a shared location, information about the location
     * @param photo Media is a photo, available sizes of the photo
     * @param sticker Media is a sticker, information about the sticker; currently, for poll options
     *     only
     * @param venue Media is a venue, information about the venue
     * @param video Media is a video, information about the video
     */
    @JsonCreator
    public PollMedia(
            @JsonProperty("animation") @Nullable Animation animation,
            @JsonProperty("audio") @Nullable Audio audio,
            @JsonProperty("document") @Nullable Document document,
            @JsonProperty("link") @Nullable Link link,
            @JsonProperty("live_photo") @Nullable LivePhoto livePhoto,
            @JsonProperty("location") @Nullable Location location,
            @JsonProperty("photo") @Nullable List<PhotoSize> photo,
            @JsonProperty("sticker") @Nullable Sticker sticker,
            @JsonProperty("venue") @Nullable Venue venue,
            @JsonProperty("video") @Nullable Video video) {
        this.animation = animation;
        this.audio = audio;
        this.document = document;
        this.link = link;
        this.livePhoto = livePhoto;
        this.location = location;
        this.photo = photo;
        this.sticker = sticker;
        this.venue = venue;
        this.video = video;
    }

    public static PollMedia of() {
        return new PollMedia(null, null, null, null, null, null, null, null, null, null);
    }

    /**
     * Media is an animation, information about the animation
     */
    public @Nullable Animation animation() {
        return animation;
    }

    /**
     * Media is an audio file, information about the file; currently, can't be received in a poll
     * option
     */
    public @Nullable Audio audio() {
        return audio;
    }

    /**
     * Media is a general file, information about the file; currently, can't be received in a poll
     * option
     */
    public @Nullable Document document() {
        return document;
    }

    /**
     * The HTTP link attached to the poll option
     */
    public @Nullable Link link() {
        return link;
    }

    /**
     * Media is a live photo, information about the live photo
     */
    public @Nullable LivePhoto livePhoto() {
        return livePhoto;
    }

    /**
     * Media is a shared location, information about the location
     */
    public @Nullable Location location() {
        return location;
    }

    /**
     * Media is a photo, available sizes of the photo
     */
    public @Nullable List<PhotoSize> photo() {
        return photo;
    }

    /**
     * Media is a sticker, information about the sticker; currently, for poll options only
     */
    public @Nullable Sticker sticker() {
        return sticker;
    }

    /**
     * Media is a venue, information about the venue
     */
    public @Nullable Venue venue() {
        return venue;
    }

    /**
     * Media is a video, information about the video
     */
    public @Nullable Video video() {
        return video;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PollMedia)) {
            return false;
        }
        PollMedia that = (PollMedia) o;
        return Objects.equals(this.animation, that.animation)
                && Objects.equals(this.audio, that.audio)
                && Objects.equals(this.document, that.document)
                && Objects.equals(this.link, that.link)
                && Objects.equals(this.livePhoto, that.livePhoto)
                && Objects.equals(this.location, that.location)
                && Objects.equals(this.photo, that.photo)
                && Objects.equals(this.sticker, that.sticker)
                && Objects.equals(this.venue, that.venue)
                && Objects.equals(this.video, that.video);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.animation, this.audio, this.document, this.link, this.livePhoto, this.location, this.photo, this.sticker, this.venue, this.video);
    }

    @Override
    public String toString() {
        return "PollMedia[animation=" + this.animation
                + ", audio=" + this.audio
                + ", document=" + this.document
                + ", link=" + this.link
                + ", livePhoto=" + this.livePhoto
                + ", location=" + this.location
                + ", photo=" + this.photo
                + ", sticker=" + this.sticker
                + ", venue=" + this.venue
                + ", video=" + this.video
                + "]";
    }
}
