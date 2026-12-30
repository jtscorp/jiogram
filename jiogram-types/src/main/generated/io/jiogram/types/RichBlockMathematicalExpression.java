package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;

/**
 * A block with a mathematical expression in LaTeX format, corresponding to the custom HTML tag
 * &lt;tg-math-block&gt;.
 *
 * @param type Type of the block, always 'mathematical_expression'
 * @param expression The mathematical expression in LaTeX format
 * @see <a href="https://core.telegram.org/bots/api#richblockmathematicalexpression">RichBlockMathematicalExpression in the Bot API</a>
 */
public record RichBlockMathematicalExpression(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
    @JsonProperty("expression") String expression
) implements RichBlock {

    public static RichBlockMathematicalExpression of(String expression) {
        return new RichBlockMathematicalExpression(RichBlockType.MATHEMATICAL_EXPRESSION, expression);
    }

    public RichBlockMathematicalExpression withExpression(String expression) {
        return new RichBlockMathematicalExpression(type, expression);
    }
}
