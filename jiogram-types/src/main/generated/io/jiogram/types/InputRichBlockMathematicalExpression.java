package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.InputRichBlockType;
import java.util.Objects;

/**
 * A block with a mathematical expression in LaTeX format, corresponding to the custom HTML tag
 * &lt;tg-math-block&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#inputrichblockmathematicalexpression">InputRichBlockMathematicalExpression in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class InputRichBlockMathematicalExpression implements InputRichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final InputRichBlockType type;

    @JsonProperty("expression")
    private final String expression;

    /**
     * Creates a new {@code InputRichBlockMathematicalExpression} instance.
     *
     * @param type Type of the block, always 'mathematical_expression'
     * @param expression The mathematical expression in LaTeX format
     */
    @JsonCreator
    public InputRichBlockMathematicalExpression(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) InputRichBlockType type,
            @JsonProperty("expression") String expression) {
        this.type = type;
        this.expression = expression;
    }

    public static InputRichBlockMathematicalExpression of(String expression) {
        return new InputRichBlockMathematicalExpression(InputRichBlockType.MATHEMATICAL_EXPRESSION, expression);
    }

    /**
     * Type of the block, always 'mathematical_expression'
     */
    public InputRichBlockType type() {
        return type;
    }

    /**
     * The mathematical expression in LaTeX format
     */
    public String expression() {
        return expression;
    }

    public InputRichBlockMathematicalExpression withExpression(String expression) {
        return new InputRichBlockMathematicalExpression(type, expression);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputRichBlockMathematicalExpression)) {
            return false;
        }
        InputRichBlockMathematicalExpression that = (InputRichBlockMathematicalExpression) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.expression, that.expression);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.expression);
    }

    @Override
    public String toString() {
        return "InputRichBlockMathematicalExpression[type=" + this.type
                + ", expression=" + this.expression
                + "]";
    }
}
