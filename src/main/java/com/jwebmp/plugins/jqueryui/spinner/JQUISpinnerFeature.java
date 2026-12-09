package com.jwebmp.plugins.jqueryui.spinner;

import com.jwebmp.plugins.jqueryui.JQUIFeature;
import com.jwebmp.core.*;
import com.jwebmp.core.base.html.interfaces.*;
import com.jwebmp.core.base.interfaces.*;
import com.jwebmp.plugins.jqueryui.spinner.options.*;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * @author GedMarc
 * @version 1.0
 * 		<p>
 * @since Mar 8, 2015
 */
public class JQUISpinnerFeature<J extends JQUISpinnerFeature<J>>
        extends JQUIFeature<JQUISpinnerOptions<?>, J> {
    /**
     * The component for the spinner
     */
    private final IComponentHierarchyBase<?, ?> selectMenu;
    /**
     * Constructs a new slider
     *
     * @param selectMenu
     */
    public JQUISpinnerFeature(IComponentHierarchyBase<?, ?> selectMenu) {
        super("JWPSelectMenuFeature");
        this.selectMenu = selectMenu;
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
     * Returns the options associated with the Spinner Object
     * <p>
     *
     * @return
     */
    @Override
    public JQUISpinnerOptions<?> getOptions() {
        if (super.getOptions() == null) {
            super.setOptions(new JQUISpinnerOptions<>());
        }
        return super.getOptions();
    }

    @Override
    public void assignFunctionsToComponent() {
        addQuery(selectorOf(selectMenu.asBase()) + "spinner(" + getOptions() + STRING_CLOSING_BRACKET_SEMICOLON
                + getNewLine());
    }
}
