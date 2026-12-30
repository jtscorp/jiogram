package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Describes a service message about a chat or a bot being removed from a community. Currently holds
 * no information.
 *
 * @see <a href="https://core.telegram.org/bots/api#communitychatremoved">CommunityChatRemoved in the Bot API</a>
 */
public record CommunityChatRemoved(

) {}
