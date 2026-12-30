package io.jiogram.types;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Custom Jackson deserializer for {@link RichText}.
 *
 * <p>In the Telegram Bot API, a {@code RichText} value can be:
 * <ul>
 *   <li>a JSON string &rarr; {@link RichText.Plain}</li>
 *   <li>a JSON array of {@code RichText} &rarr; {@link RichText.Sequence}</li>
 *   <li>a JSON object discriminated by {@code type} &rarr; concrete {@code RichText*} record,
 *       or {@link RichTextUnknown} for types added in future Bot API versions</li>
 * </ul>
 */
public final class RichTextDeserializer extends JsonDeserializer<RichText> {

    private static final Map<String, Class<? extends RichText>> SUBTYPES = Map.ofEntries(
        Map.entry("bold", RichTextBold.class),
        Map.entry("italic", RichTextItalic.class),
        Map.entry("underline", RichTextUnderline.class),
        Map.entry("strikethrough", RichTextStrikethrough.class),
        Map.entry("spoiler", RichTextSpoiler.class),
        Map.entry("date_time", RichTextDateTime.class),
        Map.entry("text_mention", RichTextTextMention.class),
        Map.entry("subscript", RichTextSubscript.class),
        Map.entry("superscript", RichTextSuperscript.class),
        Map.entry("marked", RichTextMarked.class),
        Map.entry("code", RichTextCode.class),
        Map.entry("custom_emoji", RichTextCustomEmoji.class),
        Map.entry("mathematical_expression", RichTextMathematicalExpression.class),
        Map.entry("url", RichTextUrl.class),
        Map.entry("email_address", RichTextEmailAddress.class),
        Map.entry("phone_number", RichTextPhoneNumber.class),
        Map.entry("bank_card_number", RichTextBankCardNumber.class),
        Map.entry("ton_address", RichTextTonAddress.class),
        Map.entry("mention", RichTextMention.class),
        Map.entry("hashtag", RichTextHashtag.class),
        Map.entry("cashtag", RichTextCashtag.class),
        Map.entry("bot_command", RichTextBotCommand.class),
        Map.entry("button", RichTextButton.class),
        Map.entry("anchor", RichTextAnchor.class),
        Map.entry("anchor_link", RichTextAnchorLink.class),
        Map.entry("reference", RichTextReference.class),
        Map.entry("reference_link", RichTextReferenceLink.class)
    );

    @Override
    public RichText deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        JsonToken token = p.currentToken();
        if (token == JsonToken.VALUE_STRING) {
            return new RichText.Plain(p.getText());
        }
        if (token == JsonToken.START_ARRAY) {
            List<RichText> items = new ArrayList<>();
            while (p.nextToken() != JsonToken.END_ARRAY) {
                items.add(deserialize(p, ctxt));
            }
            return new RichText.Sequence(items);
        }
        if (token == JsonToken.START_OBJECT) {
            JsonNode node = p.getCodec().readTree(p);
            JsonNode typeNode = node.get("type");
            String type = typeNode != null && typeNode.isTextual() ? typeNode.asText() : null;
            Class<? extends RichText> target = type != null
                ? SUBTYPES.getOrDefault(type, RichTextUnknown.class)
                : RichTextUnknown.class;
            return ctxt.readTreeAsValue(node, target);
        }
        return ctxt.reportInputMismatch(RichText.class,
            "Expected String, Array, or Object for RichText, got %s", token);
    }
}
