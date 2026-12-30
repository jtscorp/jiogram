package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Community;

/**
 * Describes a service message about a chat being joined by a user from a community.
 *
 * @param community The community from which the chat was joined
 * @see <a href="https://core.telegram.org/bots/api#communitychatjoined">CommunityChatJoined in the Bot API</a>
 */
public record CommunityChatJoined(
    @JsonProperty("community") Community community
) {

    public CommunityChatJoined withCommunity(Community community) {
        return new CommunityChatJoined(community);
    }
}
