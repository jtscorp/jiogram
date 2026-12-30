package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

/**
 * Describes a service message about a chat or a bot being removed from a community. Currently holds
 * no information.
 *
 * @see <a href="https://core.telegram.org/bots/api#communitychatremoved">CommunityChatRemoved in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class CommunityChatRemoved {

    /**
     * Creates a new {@code CommunityChatRemoved} instance.
     */
    public CommunityChatRemoved() {
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CommunityChatRemoved;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public String toString() {
        return "CommunityChatRemoved[]";
    }
}
