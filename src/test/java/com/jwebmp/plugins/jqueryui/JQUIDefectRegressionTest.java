/*
 * Copyright (C) 2026 JWebMP contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.jwebmp.plugins.jqueryui;

import com.jwebmp.plugins.jqueryui.accordion.JQUIAccordion;
import com.jwebmp.plugins.jqueryui.autocomplete.JQUIAutoComplete;
import com.jwebmp.plugins.jqueryui.autocomplete.JQUIAutoCompleteInput;
import com.jwebmp.plugins.jqueryui.datepicker.JQUIDatePicker;
import com.jwebmp.plugins.jqueryui.datepicker.JQUIDatePickerFeature;
import com.jwebmp.plugins.jqueryui.dialog.options.JQUIDialogOptions;
import com.jwebmp.plugins.jqueryui.menu.JQUIMenuItem;
import com.jwebmp.plugins.jqueryui.slider.JQUISlider;
import com.jwebmp.plugins.jqueryui.slider.enumerations.SliderRanges;
import com.jwebmp.plugins.jqueryui.spinner.JQUISpinner;
import com.jwebmp.plugins.jqueryui.spinner.JQUISpinnerInput;
import com.jwebmp.plugins.jqueryui.tooltips.options.JQUITooltipOptions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

/**
 * One test per defect that the browser verification of the jQuery UI plugin found and that was fixed in the Java; the
 * matching browser specs prove the behaviour in a real browser, these pin it without one.
 */
@SuppressWarnings({"unchecked", "rawtypes"})
class JQUIDefectRegressionTest {

    private static Date day(int year, int month, int dayOfMonth) {
        return Date.from(LocalDate.of(year, month, dayOfMonth).atTime(12, 0).atZone(ZoneId.systemDefault()).toInstant());
    }

    // autocomplete setInput

    @Test
    void autoCompleteSetInputReplacesTheInputAndMovesTheWidgetAndItsOptions() {
        JQUIAutoComplete auto = new JQUIAutoComplete<>("Language");
        auto.setID("ac");
        auto.getInput().setID("old-input");
        auto.getOptions().addOption("Java");
        JQUIAutoCompleteInput replacement = new JQUIAutoCompleteInput<>();
        replacement.setID("new-input");

        Assertions.assertSame(auto, auto.setInput(replacement), "returns the self type so calls chain");
        Assertions.assertSame(replacement, auto.getInput());

        String html = auto.toString(true);
        Assertions.assertTrue(html.contains("id=\"new-input\""), html);
        Assertions.assertFalse(html.contains("old-input"), "the replaced input is no longer rendered: " + html);
        Assertions.assertTrue(html.contains("for=\"new-input\""), "the label follows the new input: " + html);

        String script = auto.renderJavascript().toString();
        Assertions.assertTrue(script.contains("$(\"#new-input\").autocomplete("), script);
        Assertions.assertFalse(script.contains("old-input"), script);
        Assertions.assertTrue(script.contains("Java"), "the options set before the swap are kept: " + script);
        Assertions.assertEquals(1, script.split("autocomplete\\(", -1).length - 1, "the widget is created once: " + script);
    }

    @Test
    void autoCompleteSetInputRejectsNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new JQUIAutoComplete<>("x").setInput(null));
    }

    // spinner setInput

    @Test
    void spinnerSetInputMovesTheWidgetAndItsOptionsToTheRenderedInput() {
        JQUISpinner spinner = new JQUISpinner<>();
        spinner.setID("sp");
        spinner.getOptions().setMax(9);
        JQUISpinnerInput replacement = new JQUISpinnerInput<>();
        replacement.setID("sp-new");

        Assertions.assertSame(spinner, spinner.setInput(replacement));
        String script = spinner.renderJavascript().toString();
        Assertions.assertTrue(script.contains("$(\"#sp-new\").spinner("), script);
        Assertions.assertTrue(script.contains("\"max\" : 9"), "the options follow the widget: " + script);
        Assertions.assertEquals(1, script.split("spinner\\(", -1).length - 1, script);
        Assertions.assertTrue(spinner.toString(true).contains("for=\"sp-new\""), "the label is wired to the input that renders");
    }

    @Test
    void spinnerSetInputRejectsNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new JQUISpinner<>().setInput(null));
    }

    // dialogClass and tooltipClass no longer exist in jQuery UI 1.14

    @Test
    void dialogClassIsSentAsTheClassesOption() {
        JQUIDialogOptions options = new JQUIDialogOptions<>();
        options.setDialogClass("fixture-dialog");
        String json = options.toString();
        Assertions.assertFalse(json.contains("dialogClass"), json);
        Assertions.assertTrue(json.contains("\"classes\""), json);
        Assertions.assertTrue(json.contains("\"ui-dialog\" : \"fixture-dialog\""), json);
        Assertions.assertEquals("fixture-dialog", options.getClasses().get("ui-dialog"));
    }

    @Test
    void dialogClassesCanBeAddedPerPartAndDoNotAppearWhenUnused() {
        JQUIDialogOptions options = new JQUIDialogOptions<>();
        Assertions.assertFalse(options.toString().contains("classes"));
        options.addClasses("ui-dialog-titlebar", "big");
        Assertions.assertTrue(options.toString().contains("\"ui-dialog-titlebar\" : \"big\""), options.toString());
    }

    @Test
    void tooltipClassIsSentAsTheClassesOption() {
        JQUITooltipOptions options = new JQUITooltipOptions<>();
        options.setTooltipClass("fixture-tip");
        String json = options.toString();
        Assertions.assertFalse(json.contains("tooltipClass"), json);
        Assertions.assertTrue(json.contains("\"ui-tooltip\" : \"fixture-tip\""), json);
    }

    // datepicker

    @Test
    void datePickerWithoutADateLeavesTheDefaultToTheWidget() {
        JQUIDatePicker picker = new JQUIDatePicker<>();
        picker.setID("dp");
        Assertions.assertEquals("$(\"#dp\").datepicker();\n", picker.renderJavascript().toString());
    }

    @Test
    void datePickerWritesTheSelectedDateInTheDateFormatOfTheWidget() {
        JQUIDatePicker picker = new JQUIDatePicker<>(day(2024, 3, 5));
        picker.setID("dp");
        picker.getOptions().setDateFormat("dd/mm/yy");
        String script = picker.renderJavascript().toString();
        Assertions.assertTrue(script.contains("\"defaultDate\" : \"05/03/2024\""), script);
        Assertions.assertTrue(script.contains("\"dateFormat\" : \"dd/mm/yy\""), script);
    }

    @Test
    void datePickerSelectedDateFollowsALaterDateFormatChangeAndNeverOverridesAnExplicitDefault() {
        JQUIDatePicker picker = new JQUIDatePicker<>(day(2024, 3, 5));
        picker.setID("dp");
        Assertions.assertTrue(picker.renderJavascript().toString().contains("\"defaultDate\" : \"03/05/2024\""), "widget default format is mm/dd/yy");
        picker.getOptions().setDateFormat("yy-mm-dd");
        Assertions.assertTrue(picker.renderJavascript().toString().contains("\"defaultDate\" : \"2024-03-05\""));
        picker.getOptions().setDefaultDate("+7");
        Assertions.assertTrue(picker.renderJavascript().toString().contains("\"defaultDate\" : \"+7\""), "an explicit default wins");
    }

    @Test
    void datePickerFormatsEveryJQueryUiToken() {
        Date date = day(2024, 3, 5);
        Assertions.assertEquals("5/3/24", JQUIDatePickerFeature.formatDate(date, "d/m/y"));
        Assertions.assertEquals("05/03/2024", JQUIDatePickerFeature.formatDate(date, "dd/mm/yy"));
        Assertions.assertEquals("Tuesday, 5 March 2024", JQUIDatePickerFeature.formatDate(date, "DD, d MM yy"));
        Assertions.assertEquals("Tue 5 Mar", JQUIDatePickerFeature.formatDate(date, "D d M"));
        Assertions.assertEquals("65", JQUIDatePickerFeature.formatDate(date, "o"));
        Assertions.assertEquals("065", JQUIDatePickerFeature.formatDate(date, "oo"));
        Assertions.assertEquals("day 5 o'clock", JQUIDatePickerFeature.formatDate(date, "'day' d 'o''clock'"));
        Assertions.assertEquals("03/05/2024", JQUIDatePickerFeature.formatDate(date, null), "null is the widget default format");
        Assertions.assertEquals(String.valueOf(date.getTime()), JQUIDatePickerFeature.formatDate(date, "@"));
    }

    // slider range

    @Test
    void sliderRangeTrueAndFalseAreBooleansAndMinAndMaxAreStrings() {
        JQUISlider slider = new JQUISlider<>();
        slider.setID("sl");
        slider.getOptions().setRange(SliderRanges.True);
        Assertions.assertTrue(slider.renderJavascript().toString().contains("\"range\" : true"), slider.renderJavascript().toString());
        slider.getOptions().setRange(SliderRanges.False);
        Assertions.assertTrue(slider.renderJavascript().toString().contains("\"range\" : false"));
        slider.getOptions().setRange(SliderRanges.Min);
        Assertions.assertTrue(slider.renderJavascript().toString().contains("\"range\" : \"min\""));
        slider.getOptions().setRange(SliderRanges.Max);
        Assertions.assertTrue(slider.renderJavascript().toString().contains("\"range\" : \"max\""));
    }

    // menu item

    @Test
    void menuItemTextIsRenderedInsideAnElementThatTheWidgetCanEnhance() {
        String html = new JQUIMenuItem<>("Alpha").toString(true);
        Assertions.assertTrue(html.contains("<li"), html);
        Assertions.assertTrue(html.contains("<div>Alpha</div>"), "jQuery UI menus only enhance items that have a child element: " + html);
    }

    @Test
    void menuItemWithoutTextHasNoChild() {
        String html = new JQUIMenuItem<>((String) null).toString(true);
        Assertions.assertFalse(html.contains("<div"), html);
    }

    // accordion

    @Test
    void accordionWithoutAHeaderOptionRendersWithoutAnError() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("acc");
        Assertions.assertDoesNotThrow(() -> accordion.toString(true));
        Assertions.assertTrue(accordion.renderJavascript().toString().contains("$(\"#acc\").accordion("));
    }
}
