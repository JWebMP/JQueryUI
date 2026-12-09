package com.jwebmp.plugins.jqueryui.spinner;

import com.jwebmp.plugins.jqueryui.spinner.options.JQUISpinnerOptions;

/**
 * @author GedMarc
 * @version 1.0
 * 		<p>
 * @since Mar 9, 2015
 */
public final class JQUISpinnerTime<J extends JQUISpinnerTime<J>> extends JQUISpinner<J> {
    /**
     * The spinner feature
     */
    private JQUISpinnerTimeFeature<?> feature;

    /**
     * Constructs a new spinner paragraph object
     * <p>
     */
    public JQUISpinnerTime() {
        this(null);
    }

    /**
     * Constructs a new spinner paragraph object
     * <p>
     *
     * @param labelText
     */
    public JQUISpinnerTime(String labelText) {
        super(labelText);
        getFeatures().clear();
        // the plain spinner feature was added to the input by the parent, the time spinner replaces it
        getInput().getFeatures().remove(getFeature());
        addFeature(getTimeFeature());
    }

    /**
     * The options of the time spinner, the options its feature renders
     *
     * @return the options, never null
     */
    @Override
    public JQUISpinnerOptions<?> getOptions() {
        return getTimeFeature().getOptions();
    }

    public JQUISpinnerTimeFeature<?> getTimeFeature() {
        if (feature == null) {
            feature = new JQUISpinnerTimeFeature<>(getInput());
        }
        return feature;
    }

    /**
     * Sets the input object. The time spinner, with the options already set on {@link #getOptions()}, moves to the new input.
     *
     * @param input the replacement input, never null
     * @return this component
     */
    @SuppressWarnings("unchecked")
    @Override
    public J setInput(JQUISpinnerInput<?, ?> input) {
        JQUISpinnerOptions<?> options = getOptions();
        getFeatures().remove(getTimeFeature());
        super.setInput(input);
        // the plain spinner feature is not wanted, the time spinner replaces it
        input.getFeatures().remove(getFeature());
        feature = new JQUISpinnerTimeFeature<>(input);
        feature.setOptions(options);
        addFeature(feature);
        return (J) this;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }
}
