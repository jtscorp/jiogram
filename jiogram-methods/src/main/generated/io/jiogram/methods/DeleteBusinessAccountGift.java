package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;

/**
 * Deletes a regular gift owned by a managed business account without receiving Telegram Stars for
 * it. Requires the can_convert_gifts_to_stars business bot right. The gift can be deleted only if
 * it isn't limited (the field total_count of the Gift is omitted) and wasn't refunded. Returns True
 * on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#deletebusinessaccountgift">deleteBusinessAccountGift in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class DeleteBusinessAccountGift implements TelegramMethod<Boolean> {

    @JsonProperty("business_connection_id")
    private final String businessConnectionId;

    @JsonProperty("owned_gift_id")
    private final String ownedGiftId;

    /**
     * Creates a new {@code DeleteBusinessAccountGift} instance.
     *
     * @param businessConnectionId Unique identifier of the business connection
     * @param ownedGiftId Unique identifier of the regular gift that should be deleted
     */
    @JsonCreator
    public DeleteBusinessAccountGift(
            @JsonProperty("business_connection_id") String businessConnectionId,
            @JsonProperty("owned_gift_id") String ownedGiftId) {
        this.businessConnectionId = businessConnectionId;
        this.ownedGiftId = ownedGiftId;
    }

    @Override
    public String apiMethod() {
        return "deleteBusinessAccountGift";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    /**
     * Unique identifier of the business connection
     */
    public String businessConnectionId() {
        return businessConnectionId;
    }

    /**
     * Unique identifier of the regular gift that should be deleted
     */
    public String ownedGiftId() {
        return ownedGiftId;
    }

    public DeleteBusinessAccountGift withBusinessConnectionId(String businessConnectionId) {
        return new DeleteBusinessAccountGift(businessConnectionId, ownedGiftId);
    }

    public DeleteBusinessAccountGift withOwnedGiftId(String ownedGiftId) {
        return new DeleteBusinessAccountGift(businessConnectionId, ownedGiftId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DeleteBusinessAccountGift)) {
            return false;
        }
        DeleteBusinessAccountGift that = (DeleteBusinessAccountGift) o;
        return Objects.equals(this.businessConnectionId, that.businessConnectionId)
                && Objects.equals(this.ownedGiftId, that.ownedGiftId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.businessConnectionId, this.ownedGiftId);
    }

    @Override
    public String toString() {
        return "DeleteBusinessAccountGift[businessConnectionId=" + this.businessConnectionId
                + ", ownedGiftId=" + this.ownedGiftId
                + "]";
    }
}
