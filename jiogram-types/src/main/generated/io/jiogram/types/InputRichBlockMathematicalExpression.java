package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;

/**
 * A block with a mathematical expression in LaTeX format, corresponding to the custom HTML tag
 * &lt;tg-math-block&gt;.
 *
 * @param type Type of the block, always 'mathematical_expression'
 * @param expression The mathematical expression in LaTeX format
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockmathematicalexpression">InputRichBlockMathematicalExpression in the Bot API</a>
 */
public record InputRichBlockMathematicalExpression(
    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
    @JsonProperty("expression") String expression
) implements InputRichBlock {

    public static InputRichBlockMathematicalExpression of(String expression) {
        return new InputRichBlockMathematicalExpression(InputRichBlockType.MATHEMATICAL_EXPRESSION, expression);
    }

    public InputRichBlockMathematicalExpression withExpression(String expression) {
        return new InputRichBlockMathematicalExpression(type, expression);
    }
}
