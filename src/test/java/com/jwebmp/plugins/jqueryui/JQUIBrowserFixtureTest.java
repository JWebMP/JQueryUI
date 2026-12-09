package com.jwebmp.plugins.jqueryui;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.Div;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.Paragraph;
import com.jwebmp.core.base.servlets.enumarations.Orientation;
import com.jwebmp.plugins.easingeffects.JQEasingAnimationEffectsPart;
import com.jwebmp.plugins.easingeffects.JQEasingEffects;
import com.jwebmp.plugins.globalize.cultures.GlobalizeCultures;
import com.jwebmp.plugins.jqueryui.accordion.JQUIAccordion;
import com.jwebmp.plugins.jqueryui.accordion.JQUIAccordionContent;
import com.jwebmp.plugins.jqueryui.accordion.enumerations.JQUIAccordionHeightStyle;
import com.jwebmp.plugins.jqueryui.autocomplete.JQUIAutoComplete;
import com.jwebmp.plugins.jqueryui.autocomplete.JQUIAutoCompleteInput;
import com.jwebmp.plugins.jqueryui.button.JQUIButton;
import com.jwebmp.plugins.jqueryui.checkboxradio.JQUICheckBox;
import com.jwebmp.plugins.jqueryui.datepicker.JQUIDatePicker;
import com.jwebmp.plugins.jqueryui.dialog.JQUIDialog;
import com.jwebmp.plugins.jqueryui.draggable.JQUIDraggable;
import com.jwebmp.plugins.jqueryui.droppable.JQUIDroppable;
import com.jwebmp.plugins.jqueryui.menu.JQUIMenu;
import com.jwebmp.plugins.jqueryui.menu.JQUIMenuItem;
import com.jwebmp.plugins.jqueryui.progressbar.JQUIProgressBar;
import com.jwebmp.plugins.jqueryui.resizable.JQUIResizable;
import com.jwebmp.plugins.jqueryui.selectable.JQUISelectable;
import com.jwebmp.plugins.jqueryui.selectmenu.JQUISelectMenu;
import com.jwebmp.plugins.jqueryui.selectmenu.JQUISelectMenuItem;
import com.jwebmp.plugins.jqueryui.slider.JQUISlider;
import com.jwebmp.plugins.jqueryui.slider.enumerations.SliderRanges;
import com.jwebmp.plugins.jqueryui.sortable.JQUISortable;
import com.jwebmp.plugins.jqueryui.sortable.JQUISortableItem;
import com.jwebmp.plugins.jqueryui.spinner.JQUISpinner;
import com.jwebmp.plugins.jqueryui.spinner.JQUISpinnerInput;
import com.jwebmp.plugins.jqueryui.tabs.JQUITabContent;
import com.jwebmp.plugins.jqueryui.tabs.JQUITabs;
import com.jwebmp.plugins.jqueryui.tooltips.JQUIToolTipFeature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * Writes the pages the headless-browser specs in {@code src/test/browser} drive in Chrome (run them with
 * {@code node ../../testlib/browser/run.mjs .} after this test). Every widget is built and configured through the
 * plugin's public API; the browser then shows what jQuery UI makes of the script the plugin renders.
 */
@SuppressWarnings({"unchecked", "rawtypes"})
class JQUIBrowserFixtureTest {

    private static JQUIAccordionContent panel(String id, String text) {
        JQUIAccordionContent content = new JQUIAccordionContent<>();
        content.setID(id);
        content.add(new Paragraph(text));
        return content;
    }

    private static JQUITabContent tabContent(String id, String text) {
        JQUITabContent content = new JQUITabContent<>();
        content.setID(id);
        content.add(new Paragraph(text));
        return content;
    }

    private static Page<?> page(com.jwebmp.core.base.ComponentHierarchyBase... components) {
        Page page = new Page<>();
        for (com.jwebmp.core.base.ComponentHierarchyBase component : components) {
            DivSimple holder = new DivSimple();
            holder.add(component);
            page.getBody().add(holder);
        }
        return page;
    }

    private static JQUIAccordion accordion(String id) {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID(id);
        accordion.addAccordianTab("First", panel(id + "-p1", "first panel"));
        accordion.addAccordianTab("Second", panel(id + "-p2", "second panel"));
        accordion.addAccordianTab("Third", panel(id + "-p3", "third panel"));
        return accordion;
    }

    private static JQUITabs tabs(String id) {
        JQUITabs tabs = new JQUITabs<>();
        tabs.setID(id);
        tabs.addTab("One", tabContent(id + "-t1", "tab one"));
        tabs.addTab("Two", tabContent(id + "-t2", "tab two"));
        tabs.addTab("Three", tabContent(id + "-t3", "tab three"));
        return tabs;
    }

    private static JQUISortable sortable(String id) {
        JQUISortable sortable = new JQUISortable<>();
        sortable.setID(id);
        for (String text : List.of("A", "B", "C")) {
            sortable.add(new JQUISortableItem<>(text));
        }
        return sortable;
    }

    private static JQUISelectMenu selectMenu(String id) {
        JQUISelectMenu menu = new JQUISelectMenu<>();
        menu.setID(id);
        for (String text : List.of("One", "Two", "Three")) {
            JQUISelectMenuItem item = new JQUISelectMenuItem<>(text.toLowerCase());
            item.setText(text);
            menu.add(item);
        }
        return menu;
    }

    private static JQUIMenu menu(String id) {
        JQUIMenu menu = new JQUIMenu<>(Orientation.VERTICAL);
        menu.setID(id);
        for (String text : List.of("Alpha", "Beta", "Gamma")) {
            menu.add(new JQUIMenuItem<>(text));
        }
        return menu;
    }

    private static JQUIAutoComplete autoComplete(String id) {
        JQUIAutoComplete auto = new JQUIAutoComplete<>("Language");
        auto.setID(id);
        auto.getInput().setID(id + "-input");
        for (String text : List.of("Java", "JavaScript", "Jakarta", "Python")) {
            auto.getOptions().addOption(text);
        }
        return auto;
    }

    @Test
    @DisplayName("Every widget with its default options")
    void defaults() {
        JQUIDatePicker datePicker = new JQUIDatePicker<>((java.util.Date) null);
        datePicker.setID("dp");
        JQUIDatePicker defaultDate = new JQUIDatePicker<>();
        defaultDate.setID("dp-today");
        JQUISlider slider = new JQUISlider<>();
        slider.setID("sld");
        JQUISpinner spinner = new JQUISpinner<>("Amount");
        spinner.getInput().setID("spn");
        JQUIProgressBar progress = new JQUIProgressBar<>();
        progress.setID("pb");
        JQUIButton button = new JQUIButton<>("Press");
        button.setID("btn");
        JQUICheckBox check = new JQUICheckBox<>("Agree");
        check.setID("chk");
        Div tipped = new Div<>();
        tipped.setID("tip");
        tipped.setText("hover me");
        tipped.addFeature(new JQUIToolTipFeature(tipped, "the tooltip text"));
        JQUIDraggable draggable = new JQUIDraggable<>();
        draggable.setID("drag");
        draggable.setText("drag me");
        JQUIDroppable droppable = new JQUIDroppable();
        droppable.setID("drop");
        droppable.setText("drop here");
        JQUIResizable resizable = new JQUIResizable<>();
        resizable.setID("rsz");
        resizable.setText("resize me");
        JQUISelectable selectable = new JQUISelectable<>();
        selectable.setID("sel");
        for (String text : List.of("a", "b", "c")) {
            selectable.add(new JQUISortableItem<>(text));
        }
        BrowserPages.write("jqueryui-defaults", page(accordion("acc"), tabs("tabs"), datePicker, defaultDate, slider,
                sortable("srt"), autoComplete("ac"), spinner, selectMenu("sm"), menu("mn"), button, check, progress,
                tipped, draggable, droppable, resizable, selectable));
    }

    @Test
    @DisplayName("Widgets with their options set")
    void configured() {
        JQUIAccordion accordion = accordion("acc");
        accordion.getOptions().setActive(1).setCollapsible(true).setHeightStyle(JQUIAccordionHeightStyle.Content)
                .setAnimate(new JQEasingAnimationEffectsPart<>(JQEasingEffects.easeOutBounce, 123));

        JQUITabs tabs = tabs("tabs");
        tabs.getOptions().setActive(2).setCollapsible(true).setHeightStyle(JQUIAccordionHeightStyle.Auto);

        JQUIDatePicker datePicker = new JQUIDatePicker<>((java.util.Date) null);
        datePicker.setID("dp");
        datePicker.getOptions().setDateFormat("yy-mm-dd").setFirstDay(1).setNumberOfMonths(2).setShowWeek(true)
                .setMinDate("2024-01-01").setMaxDate("2030-12-31").setChangeMonth(true).setChangeYear(true)
                .setShowButtonPanel(true).setDefaultDate("2025-03-15");

        JQUIDatePicker dated = new JQUIDatePicker<>(java.util.Date.from(java.time.LocalDate.of(2025, 3, 15)
                .atStartOfDay(java.time.ZoneId.systemDefault()).toInstant()));
        dated.setID("dp-dated");
        dated.getOptions().setDateFormat("dd/mm/yy");

        JQUISlider slider = new JQUISlider<>();
        slider.setID("sld");
        slider.getOptions().setMin(10).setMax(50).setStep(5).setValue(25).setOrientation(Orientation.HORIZONTAL)
                .setRange(SliderRanges.Min);

        JQUISlider rangeSlider = new JQUISlider<>();
        rangeSlider.setID("sld-range");
        rangeSlider.getOptions().setMin(0).setMax(100).setRange(SliderRanges.True).setValues(List.of(20, 70));

        JQUISlider vertical = new JQUISlider<>();
        vertical.setID("sld-vertical");
        vertical.getOptions().setOrientation(Orientation.VERTICAL).setValue(30);

        JQUISortable sortable = sortable("srt");
        sortable.getOptions().setDelay(0).setDistance(1).setOpacity(0.5).setPlaceholder("ui-state-highlight");

        JQUISpinner spinner = new JQUISpinner<>("Amount");
        spinner.getInput().setID("spn");
        spinner.getOptions().setMin(0).setMax(20).setStep(2);

        JQUISpinner decimal = new JQUISpinner<>("Decimal");
        decimal.getInput().setID("spn-dec");
        decimal.getOptions().setStep(0.5).setMin(0).setMax(10);

        JQUIProgressBar progress = new JQUIProgressBar<>();
        progress.setID("pb");
        progress.getOptions().setMax(200).setValue(50);

        JQUIAutoComplete auto = autoComplete("ac");
        auto.getOptions().setMinLength(2).setDelay(0).setAutoFocus(true);

        JQUIMenu menu = menu("mn");
        JQUISelectMenu select = selectMenu("sm");
        JQUIButton button = new JQUIButton<>("Press");
        button.setID("btn");
        button.getOptions().setLabel("Relabelled").setDisabled(false);
        JQUICheckBox check = new JQUICheckBox<>("Agree");
        check.setID("chk");
        check.getOptions().setIcon("ui-icon-check");
        BrowserPages.write("jqueryui-configured", page(accordion, tabs, datePicker, dated, slider, rangeSlider,
                vertical, sortable, spinner, decimal, progress, auto, menu, select, button, check));
    }

    @Test
    @DisplayName("Dialogs: modal and configured, default, and one that starts closed")
    void dialogs() {
        JQUIDialog dialog = new JQUIDialog<>("Configured dialog");
        dialog.setID("dlg");
        dialog.add(new Paragraph("dialog body"));
        dialog.getOptions().setModal(true).setWidth(420).setHeight(240).setMinWidth(200).setCloseOnEscape(true)
                .setDraggable(false).setResizable(false).setDialogClass("fixture-dialog").setCloseText("Dismiss");

        JQUIDialog closed = new JQUIDialog<>("Closed dialog");
        closed.setID("dlg-closed");
        closed.add(new Paragraph("closed dialog body"));
        closed.getOptions().setAutoOpen(false);

        BrowserPages.write("jqueryui-dialog", page(dialog, closed));
        JQUIDialog plain = new JQUIDialog<>("Plain dialog");
        plain.setID("dlg-plain");
        plain.add(new Paragraph("plain body"));
        BrowserPages.write("jqueryui-dialog-default", page(plain));
    }

    @Test
    @DisplayName("Spinner whose input was replaced with setInput")
    void spinnerSetInput() {
        JQUISpinner spinner = new JQUISpinner<>("Amount");
        spinner.getInput().setID("old-spinner");
        JQUISpinnerInput replacement = new JQUISpinnerInput<>();
        replacement.setID("new-spinner");
        spinner.setInput(replacement);
        spinner.getOptions().setMin(0).setMax(9).setStep(3);
        BrowserPages.write("jqueryui-spinner-setinput", page(spinner));
    }

    @Test
    @DisplayName("Spinner with a number format and a Globalize culture")
    void spinnerCulture() {
        JQUISpinner spinner = new JQUISpinner<>("Amount");
        spinner.getInput().setID("spn-culture");
        spinner.getOptions().setNumberFormat("n").setMin(0).setMax(10000).setStep(1);
        spinner.addGlobalization(GlobalizeCultures.fr);
        BrowserPages.write("jqueryui-spinner-culture", page(spinner));
    }

    @Test
    @DisplayName("Tooltip with a class and tracking")
    void tooltip() {
        Div tipped = new Div<>();
        tipped.setID("tip2");
        tipped.setText("hover me too");
        JQUIToolTipFeature feature = new JQUIToolTipFeature(tipped, "classy tip");
        feature.getOptions().setTooltipClass("fixture-tip").setTrack(true);
        tipped.addFeature(feature);
        BrowserPages.write("jqueryui-tooltip", page(tipped));
    }

    @Test
    @DisplayName("Widgets created disabled")
    void disabled() {
        JQUIAccordion accordion = accordion("acc");
        accordion.getOptions().setDisabled(true);
        JQUITabs tabs = tabs("tabs");
        tabs.getOptions().setDisabled(true);
        JQUISlider slider = new JQUISlider<>();
        slider.setID("sld");
        slider.getOptions().setDisabled(true).setValue(10);
        JQUISortable sortable = sortable("srt");
        sortable.getOptions().setDisabled(true);
        JQUISpinner spinner = new JQUISpinner<>("Amount");
        spinner.getInput().setID("spn");
        spinner.getOptions().setDisabled(true);
        JQUIProgressBar progress = new JQUIProgressBar<>();
        progress.setID("pb");
        progress.getOptions().setDisabled(true).setValue(10);
        JQUIAutoComplete auto = autoComplete("ac");
        auto.getOptions().setDisabled(true);
        JQUIMenu menu = menu("mn");
        menu.getOptions().setDisabled(true);
        JQUISelectMenu select = selectMenu("sm");
        select.getOptions().setDisabled(true);
        JQUIButton button = new JQUIButton<>("Press");
        button.setID("btn");
        button.getOptions().setDisabled(true);
        BrowserPages.write("jqueryui-disabled", page(accordion, tabs, slider, sortable, spinner, progress, auto, menu,
                select, button));
    }

    @Test
    @DisplayName("Empty and degenerate widgets")
    void empty() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("acc");
        JQUITabs tabs = new JQUITabs<>();
        tabs.setID("tabs");
        JQUISortable sortable = new JQUISortable<>();
        sortable.setID("srt");
        JQUIMenu menu = new JQUIMenu<>(Orientation.VERTICAL);
        menu.setID("mn");
        JQUISelectMenu select = new JQUISelectMenu<>();
        select.setID("sm");
        JQUIAutoComplete auto = new JQUIAutoComplete<>("Nothing");
        auto.setID("ac");
        auto.getInput().setID("ac-input");
        JQUISlider slider = new JQUISlider<>();
        slider.setID("sld");
        slider.getOptions().setMin(10).setMax(5).setValue(100);
        JQUIProgressBar progress = new JQUIProgressBar<>();
        progress.setID("pb");
        progress.getOptions().setMax(100).setValue(500);
        BrowserPages.write("jqueryui-empty", page(accordion, tabs, sortable, menu, select, auto, slider, progress));
    }

    @Test
    @DisplayName("Autocomplete whose input was replaced with setInput")
    void autoCompleteSetInput() {
        JQUIAutoComplete auto = new JQUIAutoComplete<>("Language");
        auto.setID("ac");
        auto.getInput().setID("old-input");
        JQUIAutoCompleteInput replacement = new JQUIAutoCompleteInput<>();
        replacement.setID("new-input");
        auto.setInput(replacement);
        for (String text : List.of("Java", "JavaScript", "Jakarta", "Python")) {
            auto.getOptions().addOption(text);
        }
        auto.getOptions().setMinLength(2);
        BrowserPages.write("jqueryui-autocomplete-setinput", page(auto));
    }
}
