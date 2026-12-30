package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;

/**
 * This object represents a disabled button which does nothing. Currently holds no information.
 *
 * @see <a href="https://core.telegram.org/bots/api#disabledbutton">DisabledButton in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class DisabledButton {

    /**
     * Creates a new {@code DisabledButton} instance.
     */
    public DisabledButton() {
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DisabledButton;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public String toString() {
        return "DisabledButton[]";
    }
}
