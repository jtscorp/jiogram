package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;

/**
 * Deletes a regular gift owned by a managed business account without receiving Telegram Stars for
 * it. Requires the can_convert_gifts_to_stars business bot right. The gift can be deleted only if
 * it isn't limited (the field total_count of the Gift is omitted) and wasn't refunded. Returns True
 * on success.
 *
 * @param businessConnectionId Unique identifier of the business connection
 * @param ownedGiftId Unique identifier of the regular gift that should be deleted
 * @see <a href="https://core.telegram.org/bots/api#deletebusinessaccountgift">deleteBusinessAccountGift in the Bot API</a>
 */
public record DeleteBusinessAccountGift(
    @JsonProperty("business_connection_id") String businessConnectionId,
    @JsonProperty("owned_gift_id") String ownedGiftId
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "deleteBusinessAccountGift";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public DeleteBusinessAccountGift withBusinessConnectionId(String businessConnectionId) {
        return new DeleteBusinessAccountGift(businessConnectionId, ownedGiftId);
    }

    public DeleteBusinessAccountGift withOwnedGiftId(String ownedGiftId) {
        return new DeleteBusinessAccountGift(businessConnectionId, ownedGiftId);
    }
}
