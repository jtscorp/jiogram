package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichTextType;

/**
 * A mathematical expression.
 *
 * @param type Type of the rich text, always 'mathematical_expression'
 * @param expression The expression in LaTeX format
 * @see <a href="https://core.telegram.org/bots/api#richtextmathematicalexpression">RichTextMathematicalExpression in the Bot API</a>
 */
@JsonDeserialize
public record RichTextMathematicalExpression(
    @JsonProperty("type") RichTextType type,
    @JsonProperty("expression") String expression
) implements RichText {

    public static RichTextMathematicalExpression of(String expression) {
        return new RichTextMathematicalExpression(RichTextType.MATHEMATICAL_EXPRESSION, expression);
    }

    public RichTextMathematicalExpression withExpression(String expression) {
        return new RichTextMathematicalExpression(type, expression);
    }
}
