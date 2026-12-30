package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.UniqueGift;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Describes a service message about a unique gift that was sent or received.
 *
 * @param gift Information about the gift
 * @param origin Origin of the gift. Currently, either 'upgrade' for gifts upgraded from regular
 *     gifts, 'transfer' for gifts transferred from other users or channels, 'resale' for gifts
 *     bought from other users, 'gifted_upgrade' for upgrades purchased after the gift was sent, or
 *     'offer' for gifts bought or sold through gift purchase offers.
 * @param text Text of the message that was added to the gift
 * @param entities Special entities that appear in the text
 * @param isPrivate True, if the sender and gift text are shown only to the gift receiver;
 *     otherwise, everyone will be able to see them
 * @param lastResaleCurrency For gifts bought from other users, the currency in which the payment
 *     for the gift was done. Currently, one of 'XTR' for Telegram Stars or 'TON' for TON grams.
 * @param lastResaleAmount For gifts bought from other users, the price paid for the gift in either
 *     Telegram Stars or nanograms
 * @param ownedGiftId Unique identifier of the received gift for the bot; only present for gifts
 *     received on behalf of business accounts
 * @param transferStarCount Number of Telegram Stars that must be paid to transfer the gift; omitted
 *     if the bot cannot transfer the gift
 * @param nextTransferDate Point in time (Unix timestamp) when the gift can be transferred. If it is
 *     in the past, then the gift can be transferred now.
 * @see <a href="https://core.telegram.org/bots/api#uniquegiftinfo">UniqueGiftInfo in the Bot API</a>
 */
public record UniqueGiftInfo(
    @JsonProperty("gift") UniqueGift gift,
    @JsonProperty("origin") String origin,
    @JsonProperty("text") @Nullable String text,
    @JsonProperty("entities") @Nullable List<MessageEntity> entities,
    @JsonProperty("is_private") @Nullable Boolean isPrivate,
    @JsonProperty("last_resale_currency") @Nullable String lastResaleCurrency,
    @JsonProperty("last_resale_amount") @Nullable Long lastResaleAmount,
    @JsonProperty("owned_gift_id") @Nullable String ownedGiftId,
    @JsonProperty("transfer_star_count") @Nullable Long transferStarCount,
    @JsonProperty("next_transfer_date") @Nullable Long nextTransferDate
) {

    public static UniqueGiftInfo of(UniqueGift gift, String origin) {
        return new UniqueGiftInfo(gift, origin, null, null, null, null, null, null, null, null);
    }

    public UniqueGiftInfo withGift(UniqueGift gift) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withOrigin(String origin) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withText(@Nullable String text) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withEntities(@Nullable List<MessageEntity> entities) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withIsPrivate(@Nullable Boolean isPrivate) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withLastResaleCurrency(@Nullable String lastResaleCurrency) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withLastResaleAmount(@Nullable Long lastResaleAmount) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withOwnedGiftId(@Nullable String ownedGiftId) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withTransferStarCount(@Nullable Long transferStarCount) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }

    public UniqueGiftInfo withNextTransferDate(@Nullable Long nextTransferDate) {
        return new UniqueGiftInfo(gift, origin, text, entities, isPrivate, lastResaleCurrency, lastResaleAmount, ownedGiftId, transferStarCount, nextTransferDate);
    }
}
