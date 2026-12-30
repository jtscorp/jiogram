package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.MessageEntity;
import io.jiogram.types.PollMedia;
import io.jiogram.types.PollOption;
import io.jiogram.types.PollType;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * This object contains information about a poll.
 *
 * @param id Unique poll identifier
 * @param question Poll question, 1-300 characters
 * @param questionEntities Special entities that appear in the question. Currently, only custom
 *     emoji entities are allowed in poll questions
 * @param options List of poll options
 * @param totalVoterCount Total number of users that voted in the poll
 * @param isClosed True, if the poll is closed
 * @param isAnonymous True, if the poll is anonymous
 * @param type Poll type, currently can be 'regular' or 'quiz'
 * @param allowsMultipleAnswers True, if the poll allows multiple answers
 * @param allowsRevoting True, if the poll allows to change the chosen answer options
 * @param membersOnly True if voting is limited to users who have been members of the chat where the
 *     poll was originally sent for more than 24 hours
 * @param countryCodes A list of two-letter ISO 3166-1 alpha-2 country codes indicating the
 *     countries from which users can vote in the poll. The country code 'FT' is used for users with
 *     anonymous numbers. If omitted, then users from any country can participate in the poll.
 * @param correctOptionIds Array of 0-based identifiers of the correct answer options. Available
 *     only for polls in quiz mode which are closed or were sent (not forwarded) by the bot or to
 *     the private chat with the bot.
 * @param explanation Text that is shown when a user chooses an incorrect answer or taps on the lamp
 *     icon in a quiz-style poll, 0-200 characters
 * @param explanationEntities Special entities like usernames, URLs, bot commands, etc. that appear
 *     in the explanation
 * @param explanationMedia Media added to the quiz explanation
 * @param openPeriod Amount of time in seconds the poll will be active after creation
 * @param closeDate Point in time (Unix timestamp) when the poll will be automatically closed
 * @param description Description of the poll; for polls inside the Message object only
 * @param descriptionEntities Special entities like usernames, URLs, bot commands, etc. that appear
 *     in the description
 * @param media Media added to the poll description; for polls inside the Message object only
 * @see <a href="https://core.telegram.org/bots/api#poll">Poll in the Bot API</a>
 */
public record Poll(
    @JsonProperty("id") String id,
    @JsonProperty("question") String question,
    @JsonProperty("question_entities") @Nullable List<MessageEntity> questionEntities,
    @JsonProperty("options") List<PollOption> options,
    @JsonProperty("total_voter_count") long totalVoterCount,
    @JsonProperty("is_closed") boolean isClosed,
    @JsonProperty("is_anonymous") boolean isAnonymous,
    @JsonProperty("type") PollType type,
    @JsonProperty("allows_multiple_answers") boolean allowsMultipleAnswers,
    @JsonProperty("allows_revoting") boolean allowsRevoting,
    @JsonProperty("members_only") boolean membersOnly,
    @JsonProperty("country_codes") @Nullable List<String> countryCodes,
    @JsonProperty("correct_option_ids") @Nullable List<Long> correctOptionIds,
    @JsonProperty("explanation") @Nullable String explanation,
    @JsonProperty("explanation_entities") @Nullable List<MessageEntity> explanationEntities,
    @JsonProperty("explanation_media") @Nullable PollMedia explanationMedia,
    @JsonProperty("open_period") @Nullable Long openPeriod,
    @JsonProperty("close_date") @Nullable Long closeDate,
    @JsonProperty("description") @Nullable String description,
    @JsonProperty("description_entities") @Nullable List<MessageEntity> descriptionEntities,
    @JsonProperty("media") @Nullable PollMedia media
) {

    public static Poll of(String id, String question, List<PollOption> options, long totalVoterCount, boolean isClosed, boolean isAnonymous, PollType type, boolean allowsMultipleAnswers, boolean allowsRevoting, boolean membersOnly) {
        return new Poll(id, question, null, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, null, null, null, null, null, null, null, null, null, null);
    }

    public Poll withId(String id) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withQuestion(String question) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withQuestionEntities(@Nullable List<MessageEntity> questionEntities) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withOptions(List<PollOption> options) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withTotalVoterCount(long totalVoterCount) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withIsClosed(boolean isClosed) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withIsAnonymous(boolean isAnonymous) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withType(PollType type) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withAllowsMultipleAnswers(boolean allowsMultipleAnswers) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withAllowsRevoting(boolean allowsRevoting) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withMembersOnly(boolean membersOnly) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withCountryCodes(@Nullable List<String> countryCodes) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withCorrectOptionIds(@Nullable List<Long> correctOptionIds) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withExplanation(@Nullable String explanation) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withExplanationEntities(@Nullable List<MessageEntity> explanationEntities) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withExplanationMedia(@Nullable PollMedia explanationMedia) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withOpenPeriod(@Nullable Long openPeriod) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withCloseDate(@Nullable Long closeDate) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withDescription(@Nullable String description) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withDescriptionEntities(@Nullable List<MessageEntity> descriptionEntities) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }

    public Poll withMedia(@Nullable PollMedia media) {
        return new Poll(id, question, questionEntities, options, totalVoterCount, isClosed, isAnonymous, type, allowsMultipleAnswers, allowsRevoting, membersOnly, countryCodes, correctOptionIds, explanation, explanationEntities, explanationMedia, openPeriod, closeDate, description, descriptionEntities, media);
    }
}
