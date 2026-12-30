package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Community;
import java.util.Objects;

/**
 * Describes a service message about a chat or a bot being added to a community.
 *
 * @see <a href="https://core.telegram.org/bots/api#communitychatadded">CommunityChatAdded in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class CommunityChatAdded {

    @JsonProperty("community")
    private final Community community;

    /**
     * Creates a new {@code CommunityChatAdded} instance.
     *
     * @param community The new community to which the chat or the bot belongs
     */
    @JsonCreator
    public CommunityChatAdded(
            @JsonProperty("community") Community community) {
        this.community = community;
    }

    /**
     * The new community to which the chat or the bot belongs
     */
    public Community community() {
        return community;
    }

    public CommunityChatAdded withCommunity(Community community) {
        return new CommunityChatAdded(community);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommunityChatAdded)) {
            return false;
        }
        CommunityChatAdded that = (CommunityChatAdded) o;
        return Objects.equals(this.community, that.community);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.community);
    }

    @Override
    public String toString() {
        return "CommunityChatAdded[community=" + this.community
                + "]";
    }
}
