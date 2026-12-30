package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.jiogram.types.RichBlockType;
import java.util.Objects;

/**
 * A block with a mathematical expression in LaTeX format, corresponding to the custom HTML tag
 * &lt;tg-math-block&gt;.
 *
 * @see <a href="https://core.telegram.org/bots/api#richblockmathematicalexpression">RichBlockMathematicalExpression in the Bot API</a>
 */
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichBlockMathematicalExpression implements RichBlock {

    @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY)
    private final RichBlockType type;

    @JsonProperty("expression")
    private final String expression;

    /**
     * Creates a new {@code RichBlockMathematicalExpression} instance.
     *
     * @param type Type of the block, always 'mathematical_expression'
     * @param expression The mathematical expression in LaTeX format
     */
    @JsonCreator
    public RichBlockMathematicalExpression(
            @JsonProperty(value = "type", access = JsonProperty.Access.WRITE_ONLY) RichBlockType type,
            @JsonProperty("expression") String expression) {
        this.type = type;
        this.expression = expression;
    }

    public static RichBlockMathematicalExpression of(String expression) {
        return new RichBlockMathematicalExpression(RichBlockType.MATHEMATICAL_EXPRESSION, expression);
    }

    /**
     * Type of the block, always 'mathematical_expression'
     */
    public RichBlockType type() {
        return type;
    }

    /**
     * The mathematical expression in LaTeX format
     */
    public String expression() {
        return expression;
    }

    public RichBlockMathematicalExpression withExpression(String expression) {
        return new RichBlockMathematicalExpression(type, expression);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichBlockMathematicalExpression)) {
            return false;
        }
        RichBlockMathematicalExpression that = (RichBlockMathematicalExpression) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.expression, that.expression);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.expression);
    }

    @Override
    public String toString() {
        return "RichBlockMathematicalExpression[type=" + this.type
                + ", expression=" + this.expression
                + "]";
    }
}
