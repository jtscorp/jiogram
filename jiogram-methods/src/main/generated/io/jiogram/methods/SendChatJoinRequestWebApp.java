package io.jiogram.methods;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.TelegramMethod;
import java.util.Objects;

/**
 * Use this method to process a received chat join request query by showing a Mini App to the user
 * before deciding the outcome. Call answerChatJoinRequestQuery to resolve the join request query
 * based on the user interaction with the Mini App. Returns True on success.
 *
 * @see <a href="https://core.telegram.org/bots/api#sendchatjoinrequestwebapp">sendChatJoinRequestWebApp in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class SendChatJoinRequestWebApp implements TelegramMethod<Boolean> {

    @JsonProperty("chat_join_request_query_id")
    private final String chatJoinRequestQueryId;

    @JsonProperty("web_app_url")
    private final String webAppUrl;

    /**
     * Creates a new {@code SendChatJoinRequestWebApp} instance.
     *
     * @param chatJoinRequestQueryId Unique identifier of the join request query
     * @param webAppUrl An HTTPS URL of a Web App to be opened with additional data as specified in
     *     Initializing Web Apps
     */
    @JsonCreator
    public SendChatJoinRequestWebApp(
            @JsonProperty("chat_join_request_query_id") String chatJoinRequestQueryId,
            @JsonProperty("web_app_url") String webAppUrl) {
        this.chatJoinRequestQueryId = chatJoinRequestQueryId;
        this.webAppUrl = webAppUrl;
    }

    @Override
    public String apiMethod() {
        return "sendChatJoinRequestWebApp";
    }

    @Override
    public String apiReturnType() {
        return "Boolean";
    }

    /**
     * Unique identifier of the join request query
     */
    public String chatJoinRequestQueryId() {
        return chatJoinRequestQueryId;
    }

    /**
     * An HTTPS URL of a Web App to be opened with additional data as specified in Initializing Web
     * Apps
     */
    public String webAppUrl() {
        return webAppUrl;
    }

    public SendChatJoinRequestWebApp withChatJoinRequestQueryId(String chatJoinRequestQueryId) {
        return new SendChatJoinRequestWebApp(chatJoinRequestQueryId, webAppUrl);
    }

    public SendChatJoinRequestWebApp withWebAppUrl(String webAppUrl) {
        return new SendChatJoinRequestWebApp(chatJoinRequestQueryId, webAppUrl);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SendChatJoinRequestWebApp)) {
            return false;
        }
        SendChatJoinRequestWebApp that = (SendChatJoinRequestWebApp) o;
        return Objects.equals(this.chatJoinRequestQueryId, that.chatJoinRequestQueryId)
                && Objects.equals(this.webAppUrl, that.webAppUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.chatJoinRequestQueryId, this.webAppUrl);
    }

    @Override
    public String toString() {
        return "SendChatJoinRequestWebApp[chatJoinRequestQueryId=" + this.chatJoinRequestQueryId
                + ", webAppUrl=" + this.webAppUrl
                + "]";
    }
}
