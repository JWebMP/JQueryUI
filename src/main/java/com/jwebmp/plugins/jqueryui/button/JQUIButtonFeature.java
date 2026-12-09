package com.jwebmp.plugins.jqueryui.button;

import com.jwebmp.plugins.jqueryui.JQUIFeature;
import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.interfaces.IComponentHierarchyBase;
import com.jwebmp.plugins.jqueryui.button.options.JQUIButtonOptions;
import jakarta.validation.constraints.NotNull;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.STRING_CLOSING_BRACKET_SEMICOLON;

/**
 * The JavaScript implementation of the JWButton
 *
 * @author MMagon
 * @version 1.0
 * @since 09 Mar 2013
 */
public class JQUIButtonFeature<J extends JQUIButtonFeature<J>>
        extends JQUIFeature<JQUIButtonOptions<?>, J> {

    /**
     * The component that we are turning into a button
     */
    private final IComponentHierarchyBase<?, ?> comp;
    /**
     * Turns a component into a button
     * <p>
     *
     * @param comp
     */
    public JQUIButtonFeature(IComponentHierarchyBase<?, ?> comp) {
        super("JWButtonFeature");
        this.comp = comp;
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
     * Returns the options for a button
     * <p>
     *
     * @return
     */
    @Override
    @NotNull
    public JQUIButtonOptions<?> getOptions() {
        if (super.getOptions() == null) {
            super.setOptions(new JQUIButtonOptions<>());
        }
        return super.getOptions();
    }

    @Override
    public void assignFunctionsToComponent() {
        addQuery(selectorOf(comp.asBase()) + "button(" + getOptions() + STRING_CLOSING_BRACKET_SEMICOLON
                + getNewLine());
    }
}
