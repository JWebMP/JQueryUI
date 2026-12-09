package com.jwebmp.plugins.jqueryui.tabs;

import com.jwebmp.plugins.jqueryui.JQUIFeature;
import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.plugins.jqueryui.tabs.options.JQUITabOptions;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * The JQuery UI Tabs Implementation
 * <p>
 *
 * @author MMagon
 * @version 1.0
 * @since 29 Mar 2013
 */
public class JQUITabsFeature<J extends JQUITabsFeature<J>> extends JQUIFeature<JQUITabOptions<?>, J> {
    /**
     * The actual tab
     */
    private final JQUITabs<?> tab;
    /**
     * The JW Tabs feature
     * <p>
     *
     * @param tab
     */
    public JQUITabsFeature(JQUITabs<?> tab) {
        super("JWTabs");
        this.tab = tab;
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
     * Returns the options fields for the tab
     * <p>
     *
     * @return
     */
    @Override
    public JQUITabOptions<?> getOptions() {
        if (super.getOptions() == null) {
            super.setOptions(new JQUITabOptions<>());
        }
        return super.getOptions();
    }

    @Override
    public void assignFunctionsToComponent() {
        addQuery(selectorOf(tab) + "tabs(" + getOptions() + STRING_CLOSING_BRACKET_SEMICOLON);
    }
}
