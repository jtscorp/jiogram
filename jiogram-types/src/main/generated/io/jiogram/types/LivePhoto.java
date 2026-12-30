package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.PhotoSize;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a live photo.
 *
 * @see <a href="https://core.telegram.org/bots/api#livephoto">LivePhoto in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class LivePhoto {

    @JsonProperty("photo")
    private final @Nullable List<PhotoSize> photo;

    @JsonProperty("file_id")
    private final String fileId;

    @JsonProperty("file_unique_id")
    private final String fileUniqueId;

    @JsonProperty("width")
    private final long width;

    @JsonProperty("height")
    private final long height;

    @JsonProperty("duration")
    private final long duration;

    @JsonProperty("mime_type")
    private final @Nullable String mimeType;

    @JsonProperty("file_size")
    private final @Nullable Long fileSize;

    /**
     * Creates a new {@code LivePhoto} instance.
     *
     * @param photo Available sizes of the corresponding static photo
     * @param fileId Identifier for the video file which can be used to download or reuse the file
     * @param fileUniqueId Unique identifier for the video file which is supposed to be the same
     *     over time and for different bots. Can't be used to download or reuse the file.
     * @param width Video width as defined by the sender
     * @param height Video height as defined by the sender
     * @param duration Duration of the video in seconds as defined by the sender
     * @param mimeType MIME type of the file as defined by the sender
     * @param fileSize File size in bytes. It can be bigger than 2^31 and some programming languages
     *     may have difficulty/silent defects in interpreting it. But it has at most 52 significant
     *     bits, so a signed 64-bit integer or double-precision float type are safe for storing this
     *     value.
     */
    @JsonCreator
    public LivePhoto(
            @JsonProperty("photo") @Nullable List<PhotoSize> photo,
            @JsonProperty("file_id") String fileId,
            @JsonProperty("file_unique_id") String fileUniqueId,
            @JsonProperty("width") long width,
            @JsonProperty("height") long height,
            @JsonProperty("duration") long duration,
            @JsonProperty("mime_type") @Nullable String mimeType,
            @JsonProperty("file_size") @Nullable Long fileSize) {
        this.photo = photo;
        this.fileId = fileId;
        this.fileUniqueId = fileUniqueId;
        this.width = width;
        this.height = height;
        this.duration = duration;
        this.mimeType = mimeType;
        this.fileSize = fileSize;
    }

    public static LivePhoto of(String fileId, String fileUniqueId, long width, long height, long duration) {
        return new LivePhoto(null, fileId, fileUniqueId, width, height, duration, null, null);
    }

    /**
     * Available sizes of the corresponding static photo
     */
    public @Nullable List<PhotoSize> photo() {
        return photo;
    }

    /**
     * Identifier for the video file which can be used to download or reuse the file
     */
    public String fileId() {
        return fileId;
    }

    /**
     * Unique identifier for the video file which is supposed to be the same over time and for
     * different bots. Can't be used to download or reuse the file.
     */
    public String fileUniqueId() {
        return fileUniqueId;
    }

    /**
     * Video width as defined by the sender
     */
    public long width() {
        return width;
    }

    /**
     * Video height as defined by the sender
     */
    public long height() {
        return height;
    }

    /**
     * Duration of the video in seconds as defined by the sender
     */
    public long duration() {
        return duration;
    }

    /**
     * MIME type of the file as defined by the sender
     */
    public @Nullable String mimeType() {
        return mimeType;
    }

    /**
     * File size in bytes. It can be bigger than 2^31 and some programming languages may have
     * difficulty/silent defects in interpreting it. But it has at most 52 significant bits, so a
     * signed 64-bit integer or double-precision float type are safe for storing this value.
     */
    public @Nullable Long fileSize() {
        return fileSize;
    }

    public LivePhoto withPhoto(@Nullable List<PhotoSize> photo) {
        return new LivePhoto(photo, fileId, fileUniqueId, width, height, duration, mimeType, fileSize);
    }

    public LivePhoto withFileId(String fileId) {
        return new LivePhoto(photo, fileId, fileUniqueId, width, height, duration, mimeType, fileSize);
    }

    public LivePhoto withFileUniqueId(String fileUniqueId) {
        return new LivePhoto(photo, fileId, fileUniqueId, width, height, duration, mimeType, fileSize);
    }

    public LivePhoto withWidth(long width) {
        return new LivePhoto(photo, fileId, fileUniqueId, width, height, duration, mimeType, fileSize);
    }

    public LivePhoto withHeight(long height) {
        return new LivePhoto(photo, fileId, fileUniqueId, width, height, duration, mimeType, fileSize);
    }

    public LivePhoto withDuration(long duration) {
        return new LivePhoto(photo, fileId, fileUniqueId, width, height, duration, mimeType, fileSize);
    }

    public LivePhoto withMimeType(@Nullable String mimeType) {
        return new LivePhoto(photo, fileId, fileUniqueId, width, height, duration, mimeType, fileSize);
    }

    public LivePhoto withFileSize(@Nullable Long fileSize) {
        return new LivePhoto(photo, fileId, fileUniqueId, width, height, duration, mimeType, fileSize);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LivePhoto)) {
            return false;
        }
        LivePhoto that = (LivePhoto) o;
        return Objects.equals(this.photo, that.photo)
                && Objects.equals(this.fileId, that.fileId)
                && Objects.equals(this.fileUniqueId, that.fileUniqueId)
                && this.width == that.width
                && this.height == that.height
                && this.duration == that.duration
                && Objects.equals(this.mimeType, that.mimeType)
                && Objects.equals(this.fileSize, that.fileSize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.photo, this.fileId, this.fileUniqueId, this.width, this.height, this.duration, this.mimeType, this.fileSize);
    }

    @Override
    public String toString() {
        return "LivePhoto[photo=" + this.photo
                + ", fileId=" + this.fileId
                + ", fileUniqueId=" + this.fileUniqueId
                + ", width=" + this.width
                + ", height=" + this.height
                + ", duration=" + this.duration
                + ", mimeType=" + this.mimeType
                + ", fileSize=" + this.fileSize
                + "]";
    }
}
