package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;

/**
 * Use this method to process a received chat join request query by showing a Mini App to the user
 * before deciding the outcome. Call answerChatJoinRequestQuery to resolve the join request query
 * based on the user interaction with the Mini App. Returns True on success.
 *
 * @param chatJoinRequestQueryId Unique identifier of the join request query
 * @param webAppUrl An HTTPS URL of a Web App to be opened with additional data as specified in
 *     Initializing Web Apps
 * @see <a href="https://core.telegram.org/bots/api#sendchatjoinrequestwebapp">sendChatJoinRequestWebApp in the Bot API</a>
 */
public record SendChatJoinRequestWebApp(
    @JsonProperty("chat_join_request_query_id") String chatJoinRequestQueryId,
    @JsonProperty("web_app_url") String webAppUrl
) implements TelegramMethod<Boolean> {

    @Override
    public String apiMethod() {
        return "sendChatJoinRequestWebApp";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    public SendChatJoinRequestWebApp withChatJoinRequestQueryId(String chatJoinRequestQueryId) {
        return new SendChatJoinRequestWebApp(chatJoinRequestQueryId, webAppUrl);
    }

    public SendChatJoinRequestWebApp withWebAppUrl(String webAppUrl) {
        return new SendChatJoinRequestWebApp(chatJoinRequestQueryId, webAppUrl);
    }
}
