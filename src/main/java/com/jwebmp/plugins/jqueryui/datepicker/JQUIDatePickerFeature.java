package com.jwebmp.plugins.jqueryui.datepicker;

import com.jwebmp.plugins.jqueryui.JQUIFeature;
import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.plugins.jqueryui.datepicker.options.JQUIDatePickerOptions;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.ZoneId;
import java.time.format.TextStyle;
import java.util.Date;
import java.util.Locale;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * @author mmagon
 */
public class JQUIDatePickerFeature<J extends JQUIDatePickerFeature<J>>
        extends JQUIFeature<JQUIDatePickerOptions<?>, J> {
    /**
     * The circular reference for the Date Picker
     */
    private final JQUIDatePicker<?> dateInput;
    /**
     * The day the picker opens on, written into the default date option when the script is rendered
     */
    private Date selectedDate;
    /**
     * The default date this feature derived from the selected date, so that an explicit default date is never replaced
     */
    private String derivedDefaultDate;
    /**
     * Constructs a new date picker JS for the given object
     * <p>
     *
     * @param dateInput
     */
    public JQUIDatePickerFeature(JQUIDatePicker<?> dateInput) {
        super("dateinput");
        this.dateInput = dateInput;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    /**
     * Return the options available for the Date Picker
     * <p>
     *
     * @return
     */
    @Override
    public JQUIDatePickerOptions<?> getOptions() {
        if (super.getOptions() == null) {
            super.setOptions(new JQUIDatePickerOptions<>());
        }
        return super.getOptions();
    }

    /**
     * The day the picker opens on.
     *
     * @return the date, null when the picker opens on the current day in the browser
     */
    public Date getSelectedDate() {
        return selectedDate;
    }

    /**
     * Sets the day the picker opens on. It is written as the default date option in the format of the date picker when the
     * script is rendered, unless a default date was set explicitly.
     *
     * @param selectedDate the date, null for the current day in the browser
     * @return this feature
     */
    @SuppressWarnings("unchecked")
    public J setSelectedDate(Date selectedDate) {
        this.selectedDate = selectedDate;
        return (J) this;
    }

    /**
     * Writes a date in a jQuery UI datepicker format ({@code d dd o oo D DD m mm M MM y yy @ !} and quoted literals, English
     * names), the form the widget needs for its default date option.
     *
     * @param date   the date, in the system time zone
     * @param format the jQuery UI date format, null for the widget default {@code mm/dd/yy}
     * @return the formatted date
     */
    public static String formatDate(Date date, String format) {
        String pattern = format == null || format.isEmpty() ? "mm/dd/yy" : format;
        LocalDate day = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            int run = 1;
            while (i + run < pattern.length() && pattern.charAt(i + run) == c) {
                run++;
            }
            switch (c) {
                case 'd' -> {
                    out.append(run > 1 ? String.format("%02d", day.getDayOfMonth()) : String.valueOf(day.getDayOfMonth()));
                    i += Math.min(run, 2) - 1;
                }
                case 'o' -> {
                    out.append(run > 1 ? String.format("%03d", day.getDayOfYear()) : String.valueOf(day.getDayOfYear()));
                    i += Math.min(run, 2) - 1;
                }
                case 'D' -> {
                    DayOfWeek dow = day.getDayOfWeek();
                    out.append(dow.getDisplayName(run > 1 ? TextStyle.FULL : TextStyle.SHORT, Locale.ENGLISH));
                    i += Math.min(run, 2) - 1;
                }
                case 'm' -> {
                    out.append(run > 1 ? String.format("%02d", day.getMonthValue()) : String.valueOf(day.getMonthValue()));
                    i += Math.min(run, 2) - 1;
                }
                case 'M' -> {
                    Month month = day.getMonth();
                    out.append(month.getDisplayName(run > 1 ? TextStyle.FULL : TextStyle.SHORT, Locale.ENGLISH));
                    i += Math.min(run, 2) - 1;
                }
                case 'y' -> {
                    out.append(run > 1 ? String.valueOf(day.getYear()) : String.format("%02d", day.getYear() % 100));
                    i += Math.min(run, 2) - 1;
                }
                case '@' -> out.append(date.getTime());
                case '!' -> out.append((day.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() + 62135596800000L) * 10000L);
                case '\'' -> {
                    if (i + 1 < pattern.length() && pattern.charAt(i + 1) == '\'') {
                        out.append('\'');
                        i++;
                    } else {
                        // a quoted literal runs to the next single quote; two quotes inside it are one literal quote
                        int j = i + 1;
                        while (j < pattern.length()) {
                            if (pattern.charAt(j) == '\'') {
                                if (j + 1 < pattern.length() && pattern.charAt(j + 1) == '\'') {
                                    out.append('\'');
                                    j += 2;
                                    continue;
                                }
                                break;
                            }
                            out.append(pattern.charAt(j));
                            j++;
                        }
                        i = j;
                    }
                }
                default -> out.append(c);
            }
        }
        return out.toString();
    }

    @Override
    public void assignFunctionsToComponent() {
        if (selectedDate != null) {
            String current = getOptions().getDefaultDate();
            if (current == null || current.equals(derivedDefaultDate)) {
                derivedDefaultDate = formatDate(selectedDate, getOptions().getDateFormat());
                getOptions().setDefaultDate(derivedDefaultDate);
            }
        }
        addQuery(selectorOf(dateInput) + "datepicker(" + getOptions() + STRING_CLOSING_BRACKET_SEMICOLON
                + getNewLine());
    }
}
