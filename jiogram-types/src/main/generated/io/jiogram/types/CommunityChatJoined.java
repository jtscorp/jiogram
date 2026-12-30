package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Community;
import java.util.Objects;

/**
 * Describes a service message about a chat being joined by a user from a community.
 *
 * @see <a href="https://core.telegram.org/bots/api#communitychatjoined">CommunityChatJoined in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class CommunityChatJoined {

    @JsonProperty("community")
    private final Community community;

    /**
     * Creates a new {@code CommunityChatJoined} instance.
     *
     * @param community The community from which the chat was joined
     */
    @JsonCreator
    public CommunityChatJoined(
            @JsonProperty("community") Community community) {
        this.community = community;
    }

    /**
     * The community from which the chat was joined
     */
    public Community community() {
        return community;
    }

    public CommunityChatJoined withCommunity(Community community) {
        return new CommunityChatJoined(community);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CommunityChatJoined)) {
            return false;
        }
        CommunityChatJoined that = (CommunityChatJoined) o;
        return Objects.equals(this.community, that.community);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.community);
    }

    @Override
    public String toString() {
        return "CommunityChatJoined[community=" + this.community
                + "]";
    }
}
