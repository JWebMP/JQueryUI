/*
 * Copyright (C) 2017 GedMarc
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
package com.jwebmp.plugins.jqueryui.button;

import com.jwebmp.core.base.html.Div;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class JQUIButtonTest {

    public JQUIButtonTest() {}

    @Test
    public void testHtml() {
        JQUIButton button = new JQUIButton("test");
        button.getOptions().setLabel("Label").setIcon("far fa-something").setDisabled(true);

        Div anything = new Div();
        anything.addFeature(new JQUIButtonFeature(anything));
        button.setID("test");
        System.out.println(button.toString(true));
    }

    @Test
    public void testJS() {
        JQUIButton button = new JQUIButton("test");
        button.setID("test");
        button.toString(true);
        System.out.println(button.renderJavascript());
        System.out.println(button.renderJavascriptAll());
    }

    /**
     * Test of getOptions method, of class JQUIButton.
     */
    @Test
    public void testGetOptions() {}

    /**
     * Test of getFeature method, of class JQUIButton.
     */
    @Test
    public void testGetFeature() {}
}
