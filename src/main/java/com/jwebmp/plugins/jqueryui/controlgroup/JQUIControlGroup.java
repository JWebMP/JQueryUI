package com.jwebmp.plugins.jqueryui.controlgroup;

import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.plugins.ComponentInformation;
import com.jwebmp.plugins.jqueryui.controlgroup.options.JQUIControlGroupOptions;

/**
 * @author GedMarc
 * @since 27 Feb 2017
 */
@ComponentInformation(
        name = "JQuery UI Control Group",
        description = "Groups multiple buttons and other widgets into one visual set.",
        url = "http://jqueryui.com/controlgroup/#default",
        wikiUrl = "https://github" + ".com/GedMarc/JWebSwing-JQueryUIPlugin/wiki")
public class JQUIControlGroup<J extends JQUIControlGroup<J>> extends DivSimple<J> {

    private JQUIControlGroupFeature<?> feature;

    /**
     * Constructs a new control group div
     */
    public JQUIControlGroup() {
        addFeature(getFeature());
    }

    /**
     * The feature that applies the control group widget to this component
     *
     * @return the feature, never null
     */
    public final JQUIControlGroupFeature<?> getFeature() {
        if (feature == null) {
            feature = new JQUIControlGroupFeature<>(this);
        }
        return feature;
    }

    /**
     * The options of the control group widget
     *
     * @return the options, never null
     */
    @Override
    public JQUIControlGroupOptions<?> getOptions() {
        return getFeature().getOptions();
    }
}
