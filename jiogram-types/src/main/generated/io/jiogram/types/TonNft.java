package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TonNftAttribute;
import io.jiogram.types.UniqueGift;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

/**
 * This object represents an NFT in the TON blockchain.
 *
 * @see <a href="https://core.telegram.org/bots/api#tonnft">TonNft in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class TonNft {

    @JsonProperty("address")
    private final String address;

    @JsonProperty("collection_address")
    private final @Nullable String collectionAddress;

    @JsonProperty("index")
    private final String index;

    @JsonProperty("name")
    private final String name;

    @JsonProperty("description")
    private final String description;

    @JsonProperty("attributes")
    private final @Nullable List<TonNftAttribute> attributes;

    @JsonProperty("gift")
    private final @Nullable UniqueGift gift;

    /**
     * Creates a new {@code TonNft} instance.
     *
     * @param address Address of the NFT
     * @param collectionAddress Address of the collection to which the NFT belongs; omitted if
     *     unknown
     * @param index Index of the NFT among all NFTs from the collection as a decimal number
     * @param name Name of the NFT
     * @param description Description of the NFT
     * @param attributes Attributes of the NFT
     * @param gift The unique gift corresponding to the NFT
     */
    @JsonCreator
    public TonNft(
            @JsonProperty("address") String address,
            @JsonProperty("collection_address") @Nullable String collectionAddress,
            @JsonProperty("index") String index,
            @JsonProperty("name") String name,
            @JsonProperty("description") String description,
            @JsonProperty("attributes") @Nullable List<TonNftAttribute> attributes,
            @JsonProperty("gift") @Nullable UniqueGift gift) {
        this.address = address;
        this.collectionAddress = collectionAddress;
        this.index = index;
        this.name = name;
        this.description = description;
        this.attributes = attributes;
        this.gift = gift;
    }

    public static TonNft of(String address, String index, String name, String description) {
        return new TonNft(address, null, index, name, description, null, null);
    }

    /**
     * Address of the NFT
     */
    public String address() {
        return address;
    }

    /**
     * Address of the collection to which the NFT belongs; omitted if unknown
     */
    public @Nullable String collectionAddress() {
        return collectionAddress;
    }

    /**
     * Index of the NFT among all NFTs from the collection as a decimal number
     */
    public String index() {
        return index;
    }

    /**
     * Name of the NFT
     */
    public String name() {
        return name;
    }

    /**
     * Description of the NFT
     */
    public String description() {
        return description;
    }

    /**
     * Attributes of the NFT
     */
    public @Nullable List<TonNftAttribute> attributes() {
        return attributes;
    }

    /**
     * The unique gift corresponding to the NFT
     */
    public @Nullable UniqueGift gift() {
        return gift;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TonNft)) {
            return false;
        }
        TonNft that = (TonNft) o;
        return Objects.equals(this.address, that.address)
                && Objects.equals(this.collectionAddress, that.collectionAddress)
                && Objects.equals(this.index, that.index)
                && Objects.equals(this.name, that.name)
                && Objects.equals(this.description, that.description)
                && Objects.equals(this.attributes, that.attributes)
                && Objects.equals(this.gift, that.gift);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.address, this.collectionAddress, this.index, this.name, this.description, this.attributes, this.gift);
    }

    @Override
    public String toString() {
        return "TonNft[address=" + this.address
                + ", collectionAddress=" + this.collectionAddress
                + ", index=" + this.index
                + ", name=" + this.name
                + ", description=" + this.description
                + ", attributes=" + this.attributes
                + ", gift=" + this.gift
                + "]";
    }
}
