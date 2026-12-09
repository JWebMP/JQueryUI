package com.jwebmp.plugins.jqueryui.spinner;

import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.plugins.ComponentInformation;
import com.jwebmp.plugins.globalize.cultures.GlobalizeCultures;
import com.jwebmp.plugins.jqueryui.spinner.interfaces.IJQUISpinner;
import com.jwebmp.plugins.jqueryui.spinner.interfaces.JQUISpinnerChildren;
import com.jwebmp.plugins.jqueryui.spinner.interfaces.JQUISpinnerEvents;
import com.jwebmp.plugins.jqueryui.spinner.interfaces.JQUISpinnerFeatures;
import com.jwebmp.plugins.jqueryui.spinner.options.JQUISpinnerOptions;

import jakarta.validation.constraints.NotNull;

/**
 * @author GedMarc
 * @version 1.0
 * <p>
 * @since Mar 9, 2015
 */
@ComponentInformation(
        name = "JQuery UI Spinner",
        description = "The Spinner, or number stepper widget, is perfect for handling all " + "kinds"
                + " of numeric input. It allows users to type a value "
                + "directly, or "
                + "modify an existing value by spinning with the "
                + "keyboard, mouse or "
                + "scrollwheel. When combined with "
                + "Globalize, you can even spin "
                + "currencies and dates in a "
                + "variety of locales.",
        url = "http://jqueryui.com/spinner/",
        wikiUrl = "https://github.com/GedMarc/JWebMP-JQueryUIPlugin/wiki")
public class JQUISpinner<J extends JQUISpinner<J>>
        extends Div<JQUISpinnerChildren, NoAttributes, JQUISpinnerFeatures, JQUISpinnerEvents, J>
        implements IJQUISpinner {
    /**
     * The header text for the spinner
     */
    private String headerText;
    /**
     * The actual input
     */
    private JQUISpinnerInput<?, ?> input;

    /**
     * The pre-child labour
     */
    private JQUISpinnerLabel<?> label;
    /**
     * The spinner feature
     */
    private JQUISpinnerFeature<?> feature;

    /**
     * Constructs a new spinner paragraph object
     * <p>
     */
    public JQUISpinner() {
        this(null);
    }

    /**
     * Constructs a new spinner paragraph object
     * <p>
     *
     * @param labelText THe label of the Spinner
     */
    public JQUISpinner(String labelText) {
        input = new JQUISpinnerInput<>();
        input.addFeature(getFeature());
        input.setID(getID() + "_spinnerInput");
        if (labelText != null) {
            label = new JQUISpinnerLabel<>(labelText);
            label.setForInputComponent(input);
        }
    }

    public final JQUISpinnerFeature<?> getFeature() {
        if (feature == null) {
            feature = new JQUISpinnerFeature<>(input);
        }
        return feature;
    }

    /**
     * Adds the specific culture to the options
     *
     * @param culture
     * @return
     */
    @SuppressWarnings("unchecked")
    @Override
    @NotNull
    public J addGlobalization(GlobalizeCultures culture) {
        getOptions().setCulture(culture);
        return (J) this;
    }

    /**
     * Returns the options associated with this spinner
     * <p>
     *
     * @return
     */
    @Override
    @NotNull
    public JQUISpinnerOptions<?> getOptions() {
        return feature.getOptions();
    }

    /**
     * Sets the header text
     *
     * @return
     */
    @Override
    public String getHeaderText() {
        return headerText;
    }

    /**
     * Returns the input option
     *
     * @return
     */
    @Override
    public JQUISpinnerInput<?, ?> getInput() {
        return input;
    }

    /**
     * Returns the label object with this spinner
     * <p>
     *
     * @return
     */
    @Override
    public JQUISpinnerLabel<?> getLabel() {
        if (label == null) {
            label = new JQUISpinnerLabel<>();
        }
        return label;
    }

    /**
     * Sets the entry label with this spinner
     * <p>
     *
     * @param label
     * @return
     */
    @SuppressWarnings("unchecked")
    @Override
    @NotNull
    public J setLabel(JQUISpinnerLabel<?> label) {
        this.label = label;
        return (J) this;
    }

    /**
     * Sets the input object. The spinner and the options already set on {@link #getOptions()} move to the new input, so the
     * widget is created on the input that is rendered.
     *
     * @param input the replacement input, never null
     * @return this component
     */
    @SuppressWarnings("unchecked")
    @Override
    public J setInput(JQUISpinnerInput<?, ?> input) {
        if (input == null) {
            throw new IllegalArgumentException("A spinner needs an input");
        }
        JQUISpinnerOptions<?> options = getFeature().getOptions();
        if (this.input != null) {
            this.input.getFeatures().remove(getFeature());
            remove(this.input);
        }
        this.input = input;
        feature = new JQUISpinnerFeature<>(input);
        feature.setOptions(options);
        input.addFeature(feature);
        return (J) this;
    }

    /**
     * Gets the header text
     *
     * @param headerText
     * @return
     */
    @SuppressWarnings("unchecked")
    @Override
    @NotNull
    public J setHeaderText(String headerText) {
        this.headerText = headerText;
        return (J) this;
    }

    @Override
    protected StringBuilder renderBeforeTag() {
        if (getLabel() != null) {
            // the input id may have been set after the label was created
            getLabel().setForInputComponent(getInput());
            return new StringBuilder()
                    .append(getCurrentTabIndentString())
                    .append(getLabel().toString(true))
                    .append(getNewLine());
        } else {
            return null;
        }
    }

    @Override
    protected void preConfigure() {
        if (!isConfigured()) {
            add(getInput());
        }
        super.preConfigure();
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
