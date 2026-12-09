package com.jwebmp.plugins.jqueryui.datepicker;

import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.attributes.NoAttributes;
import com.jwebmp.core.plugins.ComponentInformation;
import com.jwebmp.plugins.jqueryui.datepicker.interfaces.IJQUIDatePicker;
import com.jwebmp.plugins.jqueryui.datepicker.interfaces.JQUIDatePickerChildren;
import com.jwebmp.plugins.jqueryui.datepicker.interfaces.JQUIDatePickerEvents;
import com.jwebmp.plugins.jqueryui.datepicker.interfaces.JQUIDatePickerFeatures;
import com.jwebmp.plugins.jqueryui.datepicker.options.JQUIDatePickerOptions;

import jakarta.validation.constraints.NotNull;
import java.util.Date;

/**
 * The DatePicker is tied to a standard form input field.
 * <p>
 * Focus on the input (click, or use the tab key) to open an interactive calendar in a small overlay. Choose a date, click elsewhere on
 * the page (blur the input), or hit the Esc key to close.
 * <p>
 * If a date is chosen, feedback is shown as the input's value.
 * <p>
 *
 * @author mmagon
 */
@ComponentInformation(
        name = "JQuery UI Date Picker",
        description = "Select a date from a popup or inline calendar",
        url = "http://jqueryui.com/datepicker/",
        wikiUrl = "https://github.com/GedMarc/JWebMP-JQueryUIPlugin/wiki")
public class JQUIDatePicker<J extends JQUIDatePicker<J>>
        extends Div<JQUIDatePickerChildren, NoAttributes, JQUIDatePickerFeatures, JQUIDatePickerEvents, J>
        implements IJQUIDatePicker {

    private JQUIDatePickerFeature<?> inputFeature;

    /**
     * Constructs a new date picker that opens on the current day in the browser, which is the widget's own default
     */
    public JQUIDatePicker() {
        this((Date) null);
    }

    /**
     * Creates a new JWDatePicker for the selected date. The date becomes the default date of the picker, written in the
     * picker's date format at the moment the script is rendered, so a later {@code setDateFormat} is respected.
     * <p>
     *
     * @param selectedDate the day the picker opens on, null for the current day in the browser
     */
    public JQUIDatePicker(Date selectedDate) {
        super();
        inputFeature = new JQUIDatePickerFeature<>(this);
        inputFeature.setSelectedDate(selectedDate);
        addFeature(inputFeature);
    }

    /**
     * A neater view
     *
     * @return
     */
    public IJQUIDatePicker asMe() {
        return this;
    }

    /**
     * Returns the options of an item
     * <p>
     *
     * @return
     */
    @Override
    @NotNull
    public JQUIDatePickerOptions<?> getOptions() {
        return getInputFeature().getOptions();
    }

    /**
     * Returns the feature of this date picker
     * <p>
     *
     * @return
     */
    @Override
    @NotNull
    public JQUIDatePickerFeature<?> getInputFeature() {
        if (inputFeature == null) {
            inputFeature = new JQUIDatePickerFeature<>(this);
        }
        return inputFeature;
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
