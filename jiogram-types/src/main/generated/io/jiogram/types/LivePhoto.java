package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.PhotoSize;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object represents a live photo.
 *
 * @param photo Available sizes of the corresponding static photo
 * @param fileId Identifier for the video file which can be used to download or reuse the file
 * @param fileUniqueId Unique identifier for the video file which is supposed to be the same over
 *     time and for different bots. Can't be used to download or reuse the file.
 * @param width Video width as defined by the sender
 * @param height Video height as defined by the sender
 * @param duration Duration of the video in seconds as defined by the sender
 * @param mimeType MIME type of the file as defined by the sender
 * @param fileSize File size in bytes. It can be bigger than 2^31 and some programming languages may
 *     have difficulty/silent defects in interpreting it. But it has at most 52 significant bits, so
 *     a signed 64-bit integer or double-precision float type are safe for storing this value.
 * @see <a href="https://core.telegram.org/bots/api#livephoto">LivePhoto in the Bot API</a>
 */
public record LivePhoto(
    @JsonProperty("photo") @Nullable List<PhotoSize> photo,
    @JsonProperty("file_id") String fileId,
    @JsonProperty("file_unique_id") String fileUniqueId,
    @JsonProperty("width") long width,
    @JsonProperty("height") long height,
    @JsonProperty("duration") long duration,
    @JsonProperty("mime_type") @Nullable String mimeType,
    @JsonProperty("file_size") @Nullable Long fileSize
) {

    public static LivePhoto of(String fileId, String fileUniqueId, long width, long height, long duration) {
        return new LivePhoto(null, fileId, fileUniqueId, width, height, duration, null, null);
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
}
