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

import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.base.interfaces.IComponentBase;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import jakarta.validation.constraints.NotNull;

/**
 * The base of the jQuery UI features.
 * <p>
 * Adding a feature to a component renders it once, straight away, before the caller has had the chance to set the
 * component id or any of the options. Left alone the script would be cached at that point and later changes would never
 * reach the output. The script of a jQuery UI feature is therefore rebuilt from the current id and options every time it
 * is rendered.
 *
 * @param <O> the options of the widget
 * @param <J> this class
 */
public abstract class JQUIFeature<O extends JavaScriptPart<?>, J extends JQUIFeature<O, J>>
        extends Feature<GlobalFeatures, O, J> {

    /**
     * Constructs a feature with the default feature name, as the core feature does
     */
    protected JQUIFeature() {
        super();
    }

    /**
     * Constructs a feature with the given unique name
     *
     * @param name the unique name of the feature
     */
    protected JQUIFeature(String name) {
        super(name);
    }

    /**
     * Renders the script from the current state of the component and the options, never from a copy cached earlier.
     */
    @Override
    @NotNull
    public StringBuilder renderJavascript() {
        getQueries().clear();
        setRenderAfterLoad(false);
        return super.renderJavascript();
    }

    /**
     * The jQuery selector of the given component, such as {@code $("#id").}. The id is read through
     * {@link IComponentBase#getID()} first so that an id that was never set is generated, rather than rendered as
     * {@code #null}.
     *
     * @param component the component the widget is applied to
     * @return the selector, ending with a dot for chaining the widget call
     */
    @NotNull
    protected String selectorOf(IComponentBase<?> component) {
        component.getID();
        return component.getJQueryID();
    }
}
