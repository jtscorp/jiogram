package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

/**
 * This object describes the theme of the screen for sharing a link to a user or a chat. Currently,
 * it can be one of
 * <br>- ChatShareThemeEmoji
 * <br>- ChatShareThemeUniqueGift
 *
 * @see <a href="https://core.telegram.org/bots/api#chatsharetheme">ChatShareTheme in the Bot API</a>
 */
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", visible = true, defaultImpl = ChatShareThemeUnknown.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = ChatShareThemeEmoji.class, name = "emoji"),
    @JsonSubTypes.Type(value = ChatShareThemeUniqueGift.class, name = "unique_gift")
})
public sealed interface ChatShareTheme permits ChatShareThemeEmoji, ChatShareThemeUniqueGift, ChatShareThemeUnknown {}
