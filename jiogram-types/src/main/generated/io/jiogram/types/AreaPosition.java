package io.jiogram.types;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Describes the position of a rectangle area on a story media or a TON wallet card.
 *
 * @param xPercentage The abscissa of the area's center, as a percentage of the media or the card
 *     width
 * @param yPercentage The ordinate of the area's center, as a percentage of the media or the card
 *     height
 * @param widthPercentage The width of the area's rectangle, as a percentage of the media or the
 *     card width
 * @param heightPercentage The height of the area's rectangle, as a percentage of the media or the
 *     card height
 * @param rotationAngle The clockwise rotation angle of the rectangle, in degrees; 0-360
 * @param cornerRadiusPercentage The radius of the rectangle corner rounding, as a percentage of the
 *     media or the card width
 * @see <a href="https://core.telegram.org/bots/api#areaposition">AreaPosition in the Bot API</a>
 */
public record AreaPosition(
    @JsonProperty("x_percentage") double xPercentage,
    @JsonProperty("y_percentage") double yPercentage,
    @JsonProperty("width_percentage") double widthPercentage,
    @JsonProperty("height_percentage") double heightPercentage,
    @JsonProperty("rotation_angle") double rotationAngle,
    @JsonProperty("corner_radius_percentage") double cornerRadiusPercentage
) {

    public AreaPosition withXPercentage(double xPercentage) {
        return new AreaPosition(xPercentage, yPercentage, widthPercentage, heightPercentage, rotationAngle, cornerRadiusPercentage);
    }

    public AreaPosition withYPercentage(double yPercentage) {
        return new AreaPosition(xPercentage, yPercentage, widthPercentage, heightPercentage, rotationAngle, cornerRadiusPercentage);
    }

    public AreaPosition withWidthPercentage(double widthPercentage) {
        return new AreaPosition(xPercentage, yPercentage, widthPercentage, heightPercentage, rotationAngle, cornerRadiusPercentage);
    }

    public AreaPosition withHeightPercentage(double heightPercentage) {
        return new AreaPosition(xPercentage, yPercentage, widthPercentage, heightPercentage, rotationAngle, cornerRadiusPercentage);
    }

    public AreaPosition withRotationAngle(double rotationAngle) {
        return new AreaPosition(xPercentage, yPercentage, widthPercentage, heightPercentage, rotationAngle, cornerRadiusPercentage);
    }

    public AreaPosition withCornerRadiusPercentage(double cornerRadiusPercentage) {
        return new AreaPosition(xPercentage, yPercentage, widthPercentage, heightPercentage, rotationAngle, cornerRadiusPercentage);
    }
}
