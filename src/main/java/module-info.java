module com.jwebmp.plugins.jqueryui {
    exports com.jwebmp.plugins.jqueryui;
    exports com.jwebmp.plugins.jqueryui.events;
    exports com.jwebmp.plugins.jqueryui.accordion;
    exports com.jwebmp.plugins.jqueryui.accordion.enumerations;
    exports com.jwebmp.plugins.jqueryui.accordion.interfaces;
    exports com.jwebmp.plugins.jqueryui.accordion.options;
    exports com.jwebmp.plugins.jqueryui.autocomplete;
    exports com.jwebmp.plugins.jqueryui.autocomplete.enumerations;
    exports com.jwebmp.plugins.jqueryui.autocomplete.interfaces;
    exports com.jwebmp.plugins.jqueryui.autocomplete.options;
    exports com.jwebmp.plugins.jqueryui.button;
    exports com.jwebmp.plugins.jqueryui.button.enumerations;
    exports com.jwebmp.plugins.jqueryui.button.interfaces;
    exports com.jwebmp.plugins.jqueryui.button.options;
    exports com.jwebmp.plugins.jqueryui.checkboxradio.interfaces;
    exports com.jwebmp.plugins.jqueryui.checkboxradio.options;
    exports com.jwebmp.plugins.jqueryui.controlgroup;
    exports com.jwebmp.plugins.jqueryui.controlgroup.options;
    exports com.jwebmp.plugins.jqueryui.datepicker;
    exports com.jwebmp.plugins.jqueryui.datepicker.interfaces;
    exports com.jwebmp.plugins.jqueryui.datepicker.options;
    exports com.jwebmp.plugins.jqueryui.dialog;
    exports com.jwebmp.plugins.jqueryui.dialog.interfaces;
    exports com.jwebmp.plugins.jqueryui.dialog.options;
    exports com.jwebmp.plugins.jqueryui.draggable;
    exports com.jwebmp.plugins.jqueryui.draggable.enumerations;
    exports com.jwebmp.plugins.jqueryui.draggable.interfaces;
    exports com.jwebmp.plugins.jqueryui.draggable.options;
    exports com.jwebmp.plugins.jqueryui.droppable;
    exports com.jwebmp.plugins.jqueryui.droppable.enumerations;
    exports com.jwebmp.plugins.jqueryui.droppable.interfaces;
    exports com.jwebmp.plugins.jqueryui.droppable.options;
    exports com.jwebmp.plugins.jqueryui.menu;
    exports com.jwebmp.plugins.jqueryui.menu.interfaces;
    exports com.jwebmp.plugins.jqueryui.menu.options;
    exports com.jwebmp.plugins.jqueryui.position;
    exports com.jwebmp.plugins.jqueryui.position.enumerations;
    exports com.jwebmp.plugins.jqueryui.position.options;
    exports com.jwebmp.plugins.jqueryui.progressbar;
    exports com.jwebmp.plugins.jqueryui.progressbar.interfaces;
    exports com.jwebmp.plugins.jqueryui.progressbar.options;
    exports com.jwebmp.plugins.jqueryui.resizable;
    exports com.jwebmp.plugins.jqueryui.resizable.interfaces;
    exports com.jwebmp.plugins.jqueryui.resizable.options;
    exports com.jwebmp.plugins.jqueryui.selectable;
    exports com.jwebmp.plugins.jqueryui.selectable.interfaces;
    exports com.jwebmp.plugins.jqueryui.selectable.options;
    exports com.jwebmp.plugins.jqueryui.selectmenu;
    exports com.jwebmp.plugins.jqueryui.selectmenu.interfaces;
    exports com.jwebmp.plugins.jqueryui.selectmenu.options;
    exports com.jwebmp.plugins.jqueryui.slider;
    exports com.jwebmp.plugins.jqueryui.slider.enumerations;
    exports com.jwebmp.plugins.jqueryui.slider.interfaces;
    exports com.jwebmp.plugins.jqueryui.slider.options;
    exports com.jwebmp.plugins.jqueryui.sortable;
    exports com.jwebmp.plugins.jqueryui.sortable.enumerations;
    exports com.jwebmp.plugins.jqueryui.sortable.interfaces;
    exports com.jwebmp.plugins.jqueryui.sortable.options;
    exports com.jwebmp.plugins.jqueryui.spinner;
    exports com.jwebmp.plugins.jqueryui.spinner.interfaces;
    exports com.jwebmp.plugins.jqueryui.spinner.options;
    exports com.jwebmp.plugins.jqueryui.tabs;
    exports com.jwebmp.plugins.jqueryui.tabs.interfaces;
    exports com.jwebmp.plugins.jqueryui.tabs.options;
    exports com.jwebmp.plugins.jqueryui.basethemes;
    exports com.jwebmp.plugins.jqueryui.tooltips;
    exports com.jwebmp.plugins.jqueryui.tooltips.interfaces;
    exports com.jwebmp.plugins.jqueryui.tooltips.options;

    requires transitive com.jwebmp.plugins.jquery;
    requires com.jwebmp.plugins.easingeffects;
    requires com.jwebmp.plugins.globalize.cultures;
    requires com.jwebmp.core.base.angular.client;
    requires com.jwebmp.client;
    requires com.jwebmp.core;
    requires com.guicedee.jsonrepresentation;

    provides com.jwebmp.core.services.IPageConfigurator with
            com.jwebmp.plugins.jqueryui.JQUIPageConfigurator;
    provides com.guicedee.client.services.config.IGuiceScanModuleExclusions with
            com.jwebmp.plugins.jqueryui.implementations.JQueryUIExclusionsModule;

    opens com.jwebmp.plugins.jqueryui to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.events to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.accordion to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.accordion.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.accordion.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.accordion.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.autocomplete to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.autocomplete.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.autocomplete.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.autocomplete.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.button to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.button.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.button.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.button.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.checkboxradio to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.checkboxradio.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.checkboxradio.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.controlgroup to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.controlgroup.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.datepicker to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.datepicker.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.datepicker.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.dialog to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.dialog.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.dialog.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.draggable to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.draggable.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.draggable.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.draggable.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.droppable to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.droppable.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.droppable.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.droppable.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.menu to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.menu.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.menu.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.position to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.position.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.position.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.progressbar to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.progressbar.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.progressbar.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.resizable to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.resizable.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.resizable.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.selectable to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.selectable.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.selectable.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.selectmenu to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.selectmenu.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.selectmenu.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.slider to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.slider.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.slider.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.slider.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.sortable to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.sortable.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.sortable.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.sortable.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.spinner to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.spinner.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.spinner.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.tabs to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.tabs.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.tabs.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.basethemes to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.tooltips to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.tooltips.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jqueryui.tooltips.options to
            tools.jackson.databind,
            com.jwebmp.core;

    exports com.jwebmp.plugins.jqueryui.checkboxradio;

    provides com.guicedee.client.services.config.IGuiceScanJarExclusions with
            com.jwebmp.plugins.jqueryui.implementations.JQueryUIExclusionsModule;
}
