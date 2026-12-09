package com.jwebmp.plugins.jqueryui.slider.enumerations;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * The available ranges for the Slider
 *
 * @author GedMarc
 */
public enum SliderRanges {

    /**
     * Enables 2 fields for entry
     */
    True,
    /**
     * Sets to 1 slider entry
     */
    False,
    /**
     * Locks the minimum
     */
    Min,
    /**
     * Locks the maximum
     */
    Max;

    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }

    /**
     * The value the widget gets: the booleans {@code true} and {@code false} for those two ranges, because jQuery UI compares
     * the option with {@code === true} and a string {@code "true"} draws no range, and {@code "min"} or {@code "max"} for
     * the other two.
     *
     * @return the JSON value of this range
     */
    @JsonValue
    public Object jsonValue() {
        return switch (this) {
            case True -> Boolean.TRUE;
            case False -> Boolean.FALSE;
            default -> toString();
        };
    }
}
