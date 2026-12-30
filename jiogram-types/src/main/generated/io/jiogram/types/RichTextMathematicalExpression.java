package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.jiogram.types.RichTextType;
import java.util.Objects;

/**
 * A mathematical expression.
 *
 * @see <a href="https://core.telegram.org/bots/api#richtextmathematicalexpression">RichTextMathematicalExpression in the Bot API</a>
 */
@JsonDeserialize
@JsonAutoDetect(getterVisibility = Visibility.NONE, isGetterVisibility = Visibility.NONE)
public final class RichTextMathematicalExpression implements RichText {

    @JsonProperty("type")
    private final RichTextType type;

    @JsonProperty("expression")
    private final String expression;

    /**
     * Creates a new {@code RichTextMathematicalExpression} instance.
     *
     * @param type Type of the rich text, always 'mathematical_expression'
     * @param expression The expression in LaTeX format
     */
    @JsonCreator
    public RichTextMathematicalExpression(
            @JsonProperty("type") RichTextType type,
            @JsonProperty("expression") String expression) {
        this.type = type;
        this.expression = expression;
    }

    public static RichTextMathematicalExpression of(String expression) {
        return new RichTextMathematicalExpression(RichTextType.MATHEMATICAL_EXPRESSION, expression);
    }

    /**
     * Type of the rich text, always 'mathematical_expression'
     */
    public RichTextType type() {
        return type;
    }

    /**
     * The expression in LaTeX format
     */
    public String expression() {
        return expression;
    }

    public RichTextMathematicalExpression withExpression(String expression) {
        return new RichTextMathematicalExpression(type, expression);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RichTextMathematicalExpression)) {
            return false;
        }
        RichTextMathematicalExpression that = (RichTextMathematicalExpression) o;
        return Objects.equals(this.type, that.type)
                && Objects.equals(this.expression, that.expression);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.expression);
    }

    @Override
    public String toString() {
        return "RichTextMathematicalExpression[type=" + this.type
                + ", expression=" + this.expression
                + "]";
    }
}
