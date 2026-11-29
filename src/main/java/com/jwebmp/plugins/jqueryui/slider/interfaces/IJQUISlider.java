package com.jwebmp.plugins.jqueryui.slider.interfaces;

import com.jwebmp.plugins.jqueryui.slider.options.JQUISliderOptions;

/**
 * @author GedMarc
 * @since 28 Feb 2017
 */
@FunctionalInterface
public interface IJQUISlider {

    /**
     * Returns the slider options
     * <p>
     *
     * @return
     */
    JQUISliderOptions getOptions();
}
