package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.Community;

/**
 * Describes a service message about a chat or a bot being added to a community.
 *
 * @param community The new community to which the chat or the bot belongs
 * @see <a href="https://core.telegram.org/bots/api#communitychatadded">CommunityChatAdded in the Bot API</a>
 */
public record CommunityChatAdded(
    @JsonProperty("community") Community community
) {

    public CommunityChatAdded withCommunity(Community community) {
        return new CommunityChatAdded(community);
    }
}
