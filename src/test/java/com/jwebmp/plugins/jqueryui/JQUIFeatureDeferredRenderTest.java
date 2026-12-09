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

import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.servlets.enumarations.ComponentTypes;
import com.jwebmp.core.base.servlets.enumarations.Orientation;
import com.jwebmp.plugins.jqueryui.autocomplete.JQUIAutoComplete;
import com.jwebmp.plugins.jqueryui.button.JQUIButton;
import com.jwebmp.plugins.jqueryui.button.JQUIButtonGroup;
import com.jwebmp.plugins.jqueryui.checkboxradio.JQUICheckBox;
import com.jwebmp.plugins.jqueryui.checkboxradio.JQUIRadioButton;
import com.jwebmp.plugins.jqueryui.controlgroup.JQUIControlGroup;
import com.jwebmp.plugins.jqueryui.datepicker.JQUIDatePicker;
import com.jwebmp.plugins.jqueryui.dialog.JQUIDialog;
import com.jwebmp.plugins.jqueryui.draggable.JQUIDraggable;
import com.jwebmp.plugins.jqueryui.droppable.JQUIDroppable;
import com.jwebmp.plugins.jqueryui.menu.JQUIMenu;
import com.jwebmp.plugins.jqueryui.position.JQUIPositionFeature;
import com.jwebmp.plugins.jqueryui.position.options.PositionOptions;
import com.jwebmp.plugins.jqueryui.progressbar.JQUIProgressBar;
import com.jwebmp.plugins.jqueryui.resizable.JQUIResizable;
import com.jwebmp.plugins.jqueryui.selectable.JQUISelectable;
import com.jwebmp.plugins.jqueryui.selectmenu.JQUISelectMenu;
import com.jwebmp.plugins.jqueryui.slider.JQUISlider;
import com.jwebmp.plugins.jqueryui.sortable.JQUISortable;
import com.jwebmp.plugins.jqueryui.spinner.JQUISpinner;
import com.jwebmp.plugins.jqueryui.spinner.JQUISpinnerTime;
import com.jwebmp.plugins.jqueryui.tabs.JQUITabs;
import com.jwebmp.plugins.jqueryui.tooltips.JQUIToolTipFeature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Date;

/**
 * Adding a feature to a component renders it immediately, when the component id is still random and the options are still
 * empty. Every jQuery UI feature must therefore build its script when it is rendered, from the id and options as they are
 * at that point. Each test constructs the component, then sets the id and an option through the public api, and asserts
 * the exact script. The negative tests assert the script when no option was set.
 */
@SuppressWarnings({"unchecked", "rawtypes"})
class JQUIFeatureDeferredRenderTest {

    private static String widget(String id, String widget, String options) {
        if (options == null) {
            return "$(\"#" + id + "\")." + widget + "();\n";
        }
        return "$(\"#" + id + "\")." + widget + "({\n  " + options + "\n});\n";
    }

    // dialog

    @Test
    void dialogRendersCurrentIdAndOptions() {
        JQUIDialog dialog = new JQUIDialog("title");
        dialog.setID("dlg");
        dialog.getOptions().setAutoOpen(true);
        Assertions.assertEquals(widget("dlg", "dialog", "\"autoOpen\" : true"),
                dialog.renderJavascript().toString());
    }

    @Test
    void dialogWithoutOptions() {
        JQUIDialog dialog = new JQUIDialog("title");
        dialog.setID("dlg");
        Assertions.assertEquals(widget("dlg", "dialog", null), dialog.renderJavascript().toString());
    }

    @Test
    void dialogFeaturesWithTheSameNameCompareWithoutRecursing() {
        JQUIDialog first = new JQUIDialog("one");
        JQUIDialog second = new JQUIDialog("two");
        Assertions.assertDoesNotThrow(() -> first.getFeatures().forEach(f -> f.equals(second.getFeatures().iterator().next())));
    }

    // tabs

    @Test
    void tabsRendersCurrentIdAndOptions() {
        JQUITabs tabs = new JQUITabs<>();
        tabs.setID("tb");
        tabs.getOptions().setCollapsible(true);
        Assertions.assertEquals(widget("tb", "tabs", "\"collapsible\" : true"), tabs.renderJavascript().toString());
    }

    @Test
    void tabsWithoutOptions() {
        JQUITabs tabs = new JQUITabs<>();
        tabs.setID("tb");
        Assertions.assertEquals(widget("tb", "tabs", null), tabs.renderJavascript().toString());
    }

    // button

    @Test
    void buttonRendersCurrentIdAndOptions() {
        JQUIButton button = new JQUIButton("text");
        button.setID("bt");
        button.getOptions().setLabel("Label");
        Assertions.assertEquals(widget("bt", "button", "\"label\" : \"Label\""),
                button.renderJavascript().toString());
    }

    @Test
    void buttonWithoutOptions() {
        JQUIButton button = new JQUIButton("text");
        button.setID("bt");
        Assertions.assertEquals(widget("bt", "button", null), button.renderJavascript().toString());
    }

    @Test
    void buttonGroupRendersCurrentIdAndOptions() {
        JQUIButtonGroup group = new JQUIButtonGroup();
        group.setID("bg");
        group.getOptions().setItems(ComponentTypes.Button);
        Assertions.assertEquals(widget("bg", "buttonset", "\"items\" : \"button\""),
                group.renderJavascript().toString());
    }

    @Test
    void buttonGroupWithoutOptions() {
        JQUIButtonGroup group = new JQUIButtonGroup();
        group.setID("bg");
        Assertions.assertEquals(widget("bg", "buttonset", null), group.renderJavascript().toString());
    }

    // checkbox radio

    @Test
    void checkBoxRendersCurrentIdAndOptions() {
        JQUICheckBox checkBox = new JQUICheckBox<>();
        checkBox.setID("cb");
        checkBox.getOptions().setIcon("icon-class");
        Assertions.assertEquals(widget("cb", "checkboxradio", "\"icon\" : \"icon-class\""),
                checkBox.renderJavascript().toString());
    }

    @Test
    void checkBoxWithoutOptions() {
        JQUICheckBox checkBox = new JQUICheckBox<>();
        checkBox.setID("cb");
        Assertions.assertEquals(widget("cb", "checkboxradio", null), checkBox.renderJavascript().toString());
    }

    @Test
    void radioButtonRendersCurrentIdAndOptions() {
        JQUIRadioButton radio = new JQUIRadioButton<>();
        radio.setID("rb");
        radio.getOptions().setIcon("icon-class");
        Assertions.assertEquals(widget("rb", "checkboxradio", "\"icon\" : \"icon-class\""),
                radio.renderJavascript().toString());
    }

    @Test
    void radioButtonWithoutOptions() {
        JQUIRadioButton radio = new JQUIRadioButton<>();
        radio.setID("rb");
        Assertions.assertEquals(widget("rb", "checkboxradio", null), radio.renderJavascript().toString());
    }

    // control group

    @Test
    void controlGroupRendersCurrentIdAndOptions() {
        JQUIControlGroup group = new JQUIControlGroup<>();
        group.setID("cg");
        group.getOptions().setDisabled(true);
        Assertions.assertEquals(widget("cg", "controlgroup", "\"disabled\" : true"),
                group.renderJavascript().toString());
    }

    @Test
    void controlGroupWithoutOptions() {
        JQUIControlGroup group = new JQUIControlGroup<>();
        group.setID("cg");
        Assertions.assertEquals(widget("cg", "controlgroup", null), group.renderJavascript().toString());
    }

    // datepicker

    @Test
    void datePickerRendersCurrentIdAndOptions() {
        JQUIDatePicker picker = new JQUIDatePicker<>((Date) null);
        picker.setID("dp");
        picker.getOptions().setAltField("#alt");
        Assertions.assertEquals(widget("dp", "datepicker", "\"altField\" : \"#alt\""),
                picker.renderJavascript().toString());
    }

    @Test
    void datePickerWithoutOptions() {
        JQUIDatePicker picker = new JQUIDatePicker<>((Date) null);
        picker.setID("dp");
        Assertions.assertEquals(widget("dp", "datepicker", null), picker.renderJavascript().toString());
    }

    // draggable

    @Test
    void draggableRendersCurrentIdAndOptions() {
        JQUIDraggable draggable = new JQUIDraggable<>();
        draggable.setID("dr");
        draggable.getOptions().setDelay(5);
        Assertions.assertEquals(widget("dr", "draggable", "\"addClasses\" : true,\n  \"delay\" : 5"), draggable.renderJavascript().toString());
    }

    @Test
    void draggableWithoutOptions() {
        JQUIDraggable draggable = new JQUIDraggable<>();
        draggable.setID("dr");
        Assertions.assertEquals(widget("dr", "draggable", "\"addClasses\" : true"), draggable.renderJavascript().toString());
    }

    // droppable

    @Test
    void droppableRendersCurrentIdAndOptions() {
        JQUIDroppable droppable = new JQUIDroppable();
        droppable.setID("dd");
        droppable.getOptions().setHoverClass("hover");
        Assertions.assertEquals(widget("dd", "droppable", "\"hoverClass\" : \"hover\""),
                droppable.renderJavascript().toString());
    }

    @Test
    void droppableWithoutOptions() {
        JQUIDroppable droppable = new JQUIDroppable();
        droppable.setID("dd");
        Assertions.assertEquals(widget("dd", "droppable", null), droppable.renderJavascript().toString());
    }

    // menu

    @Test
    void menuRendersCurrentIdAndOptions() {
        JQUIMenu menu = new JQUIMenu<>(Orientation.VERTICAL);
        menu.setID("mn");
        menu.getOptions().setDisabled(true);
        Assertions.assertEquals(widget("mn", "menu", "\"disabled\" : true"), menu.renderJavascript().toString());
    }

    @Test
    void menuWithoutOptions() {
        JQUIMenu menu = new JQUIMenu<>(Orientation.VERTICAL);
        menu.setID("mn");
        Assertions.assertEquals(widget("mn", "menu", null), menu.renderJavascript().toString());
    }

    // position

    @Test
    void positionRendersCurrentIdAndOptions() {
        Div div = new Div();
        PositionOptions options = new PositionOptions<>();
        div.addFeature(new JQUIPositionFeature(div, options));
        div.setID("ps");
        options.setOf("body");
        Assertions.assertEquals(widget("ps", "position", "\"of\" : \"body\""), div.renderJavascript().toString());
    }

    @Test
    void positionWithoutOptions() {
        Div div = new Div();
        div.addFeature(new JQUIPositionFeature(div, new PositionOptions<>()));
        div.setID("ps");
        Assertions.assertEquals(widget("ps", "position", null), div.renderJavascript().toString());
    }

    // progress bar

    @Test
    void progressBarRendersCurrentIdAndOptions() {
        JQUIProgressBar bar = new JQUIProgressBar<>();
        bar.setID("pb");
        bar.getOptions().setValue(5);
        Assertions.assertEquals(widget("pb", "progressbar", "\"value\" : 5"), bar.renderJavascript().toString());
    }

    @Test
    void progressBarWithoutOptions() {
        JQUIProgressBar bar = new JQUIProgressBar<>();
        bar.setID("pb");
        Assertions.assertEquals(widget("pb", "progressbar", null), bar.renderJavascript().toString());
    }

    // resizable

    @Test
    void resizableRendersCurrentIdAndOptions() {
        JQUIResizable resizable = new JQUIResizable<>();
        resizable.setID("rz");
        resizable.getOptions().setDelay(5);
        Assertions.assertEquals(widget("rz", "resizable", "\"delay\" : 5"), resizable.renderJavascript().toString());
    }

    @Test
    void resizableWithoutOptions() {
        JQUIResizable resizable = new JQUIResizable<>();
        resizable.setID("rz");
        Assertions.assertEquals(widget("rz", "resizable", null), resizable.renderJavascript().toString());
    }

    // selectable

    @Test
    void selectableRendersCurrentIdAndOptions() {
        JQUISelectable selectable = new JQUISelectable<>();
        selectable.setID("sl");
        selectable.getOptions().setDelay(5);
        Assertions.assertEquals(widget("sl", "selectable", "\"autoRefresh\" : true,\n  \"delay\" : 5"), selectable.renderJavascript().toString());
    }

    @Test
    void selectableWithoutOptions() {
        JQUISelectable selectable = new JQUISelectable<>();
        selectable.setID("sl");
        Assertions.assertEquals(widget("sl", "selectable", "\"autoRefresh\" : true"), selectable.renderJavascript().toString());
    }

    // select menu

    @Test
    void selectMenuRendersCurrentIdAndOptions() {
        JQUISelectMenu menu = new JQUISelectMenu<>();
        menu.setID("sm");
        menu.getOptions().setDisabled(true);
        Assertions.assertEquals(widget("sm", "selectmenu", "\"disabled\" : true"), menu.renderJavascript().toString());
    }

    @Test
    void selectMenuWithoutOptions() {
        JQUISelectMenu menu = new JQUISelectMenu<>();
        menu.setID("sm");
        Assertions.assertEquals(widget("sm", "selectmenu", null), menu.renderJavascript().toString());
    }

    // slider

    @Test
    void sliderRendersCurrentIdAndOptions() {
        JQUISlider slider = new JQUISlider<>();
        slider.setID("sd");
        slider.getOptions().setMax(10);
        Assertions.assertEquals(widget("sd", "slider", "\"max\" : 10"), slider.renderJavascript().toString());
    }

    @Test
    void sliderWithoutOptions() {
        JQUISlider slider = new JQUISlider<>();
        slider.setID("sd");
        Assertions.assertEquals(widget("sd", "slider", null), slider.renderJavascript().toString());
    }

    // sortable

    @Test
    void sortableRendersCurrentIdAndOptions() {
        JQUISortable sortable = new JQUISortable<>();
        sortable.setID("so");
        sortable.getOptions().setDelay(5);
        Assertions.assertEquals(widget("so", "sortable", "\"delay\" : 5"), sortable.renderJavascript().toString());
    }

    @Test
    void sortableWithoutOptions() {
        JQUISortable sortable = new JQUISortable<>();
        sortable.setID("so");
        Assertions.assertEquals(widget("so", "sortable", null), sortable.renderJavascript().toString());
    }

    // spinner (the widget is applied to the input)

    @Test
    void spinnerRendersCurrentIdAndOptions() {
        JQUISpinner spinner = new JQUISpinner<>();
        spinner.getInput().setID("sp");
        spinner.getOptions().setMax(10);
        Assertions.assertEquals(widget("sp", "spinner", "\"max\" : 10"),
                spinner.getInput().renderJavascript().toString());
    }

    @Test
    void spinnerWithoutOptions() {
        JQUISpinner spinner = new JQUISpinner<>();
        spinner.getInput().setID("sp");
        Assertions.assertEquals(widget("sp", "spinner", null), spinner.getInput().renderJavascript().toString());
    }

    @Test
    void spinnerIntegerStepRendersWithoutADecimal() {
        JQUISpinner spinner = new JQUISpinner<>();
        spinner.getInput().setID("sp");
        spinner.getOptions().setStep(2);
        Assertions.assertEquals(widget("sp", "spinner", "\"step\" : 2"), spinner.getInput().renderJavascript().toString());
    }

    @Test
    void spinnerDecimalStepRendersWithItsDecimal() {
        JQUISpinner spinner = new JQUISpinner<>();
        spinner.getInput().setID("sp");
        spinner.getOptions().setStep(2.5);
        Assertions.assertEquals(widget("sp", "spinner", "\"step\" : 2.5"), spinner.getInput().renderJavascript().toString());
    }

    @Test
    void spinnerTimeRendersCurrentIdAndOptions() {
        JQUISpinnerTime spinner = new JQUISpinnerTime<>();
        spinner.getInput().setID("st");
        spinner.getTimeFeature().getOptions().setMax(10);
        Assertions.assertEquals(widget("st", "timespinner", "\"max\" : 10"), spinner.renderJavascript().toString());
    }

    @Test
    void spinnerTimeOptionsOfTheComponentAreTheOnesRendered() {
        JQUISpinnerTime spinner = new JQUISpinnerTime<>();
        spinner.getInput().setID("st");
        spinner.getOptions().setMax(10);
        Assertions.assertEquals(widget("st", "timespinner", "\"max\" : 10"), spinner.renderJavascript().toString());
        Assertions.assertEquals("", spinner.getInput().renderJavascript().toString());
    }

    @Test
    void spinnerTimeWithoutOptions() {
        JQUISpinnerTime spinner = new JQUISpinnerTime<>();
        spinner.getInput().setID("st");
        Assertions.assertEquals(widget("st", "timespinner", null), spinner.renderJavascript().toString());
    }

    // tooltip

    @Test
    void toolTipRendersCurrentIdAndOptions() {
        Div div = new Div();
        JQUIToolTipFeature tooltip = new JQUIToolTipFeature(div);
        div.addFeature(tooltip);
        div.setID("tt");
        tooltip.getOptions().setTrack(true);
        Assertions.assertEquals(widget("tt", "tooltip", "\"track\" : true"), div.renderJavascript().toString());
    }

    @Test
    void toolTipWithoutOptions() {
        Div div = new Div();
        div.addFeature(new JQUIToolTipFeature(div));
        div.setID("tt");
        Assertions.assertEquals(widget("tt", "tooltip", null), div.renderJavascript().toString());
    }

    // auto complete (the widget is applied to the input)

    @Test
    void autoCompleteWithoutOptions() {
        JQUIAutoComplete autoComplete = new JQUIAutoComplete("label");
        autoComplete.getInput().setID("ac");
        Assertions.assertEquals(widget("ac", "autocomplete", "\"source\" : []"), autoComplete.renderJavascript().toString());
    }
}
