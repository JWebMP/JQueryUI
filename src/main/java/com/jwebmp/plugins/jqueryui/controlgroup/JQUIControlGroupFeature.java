package com.jwebmp.plugins.jqueryui.controlgroup;

import com.jwebmp.plugins.jqueryui.JQUIFeature;
import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.jqueryui.controlgroup.options.JQUIControlGroupOptions;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.*;

/**
 * @author GedMarc
 * @version 1.0
 * 		<p>
 * 		<p>
 * @since Mar 8, 2015
 */
public class JQUIControlGroupFeature<J extends JQUIControlGroupFeature<J>>
        extends JQUIFeature<JavaScriptPart<?>, J> {
    private final IComponentHierarchyBase<?, ?> checkBoxGroup;

    /**
     * Configures a new check box group
     * <p>
     *
     * @param checkBoxGroup
     * 		The group to apply to
     */
    public JQUIControlGroupFeature(IComponentHierarchyBase<?, ?> checkBoxGroup) {
        super("JWCheckBoxGroupFeature");
        this.checkBoxGroup = checkBoxGroup;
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
     * The options of the control group, never null
     *
     * @return the options
     */
    @Override
    public JQUIControlGroupOptions<?> getOptions() {
        if (!(super.getOptions() instanceof JQUIControlGroupOptions<?>)) {
            super.setOptions(new JQUIControlGroupOptions<>());
        }
        return (JQUIControlGroupOptions<?>) super.getOptions();
    }

    @Override
    public void assignFunctionsToComponent() {
        addQuery(selectorOf(checkBoxGroup.asBase()) + "controlgroup(" + getOptions()
                + STRING_CLOSING_BRACKET_SEMICOLON);
    }
}
