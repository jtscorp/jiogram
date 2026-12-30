package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputPollOptionMedia;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.ParseMode;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object contains information about one answer option in a poll to be sent.
 *
 * @param text Option text, 1-100 characters
 * @param textParseMode Mode for parsing entities in the text. See formatting options for more
 *     details. Currently, only custom emoji entities are allowed.
 * @param textEntities A JSON-serialized list of special entities that appear in the poll option
 *     text. It can be specified instead of text_parse_mode.
 * @param media Media added to the poll option
 * @see <a href="https://core.telegram.org/bots/api#inputpolloption">InputPollOption in the Bot API</a>
 */
public record InputPollOption(
    @JsonProperty("text") String text,
    @JsonProperty("text_parse_mode") @Nullable ParseMode textParseMode,
    @JsonProperty("text_entities") @Nullable List<MessageEntity> textEntities,
    @JsonProperty("media") @Nullable InputPollOptionMedia media
) {

    public static InputPollOption of(String text) {
        return new InputPollOption(text, null, null, null);
    }

    public InputPollOption withText(String text) {
        return new InputPollOption(text, textParseMode, textEntities, media);
    }

    public InputPollOption withTextParseMode(@Nullable ParseMode textParseMode) {
        return new InputPollOption(text, textParseMode, textEntities, media);
    }

    public InputPollOption withTextEntities(@Nullable List<MessageEntity> textEntities) {
        return new InputPollOption(text, textParseMode, textEntities, media);
    }

    public InputPollOption withMedia(@Nullable InputPollOptionMedia media) {
        return new InputPollOption(text, textParseMode, textEntities, media);
    }
}
