package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TonNftAttribute;
import io.jiogram.types.UniqueGift;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object represents an NFT in the TON blockchain.
 *
 * @param address Address of the NFT
 * @param collectionAddress Address of the collection to which the NFT belongs; omitted if unknown
 * @param index Index of the NFT among all NFTs from the collection as a decimal number
 * @param name Name of the NFT
 * @param description Description of the NFT
 * @param attributes Attributes of the NFT
 * @param gift The unique gift corresponding to the NFT
 * @see <a href="https://core.telegram.org/bots/api#tonnft">TonNft in the Bot API</a>
 */
public record TonNft(
    @JsonProperty("address") String address,
    @JsonProperty("collection_address") @Nullable String collectionAddress,
    @JsonProperty("index") String index,
    @JsonProperty("name") String name,
    @JsonProperty("description") String description,
    @JsonProperty("attributes") @Nullable List<TonNftAttribute> attributes,
    @JsonProperty("gift") @Nullable UniqueGift gift
) {

    public static TonNft of(String address, String index, String name, String description) {
        return new TonNft(address, null, index, name, description, null, null);
    }

    public TonNft withAddress(String address) {
        return new TonNft(address, collectionAddress, index, name, description, attributes, gift);
    }

    public TonNft withCollectionAddress(@Nullable String collectionAddress) {
        return new TonNft(address, collectionAddress, index, name, description, attributes, gift);
    }

    public TonNft withIndex(String index) {
        return new TonNft(address, collectionAddress, index, name, description, attributes, gift);
    }

    public TonNft withName(String name) {
        return new TonNft(address, collectionAddress, index, name, description, attributes, gift);
    }

    public TonNft withDescription(String description) {
        return new TonNft(address, collectionAddress, index, name, description, attributes, gift);
    }

    public TonNft withAttributes(@Nullable List<TonNftAttribute> attributes) {
        return new TonNft(address, collectionAddress, index, name, description, attributes, gift);
    }

    public TonNft withGift(@Nullable UniqueGift gift) {
        return new TonNft(address, collectionAddress, index, name, description, attributes, gift);
    }
}
