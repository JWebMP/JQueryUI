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

package com.jwebmp.plugins.jqueryui.checkboxradio;

import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class JQUICheckBoxTest {

    public JQUICheckBoxTest() {}

    @Test
    public void testGetLabel() {
        JQUICheckBox<?> cb = new JQUICheckBox<>();
        cb.setValue("Value 1").getOptions().setIcon("Icon").getClasses().put("class1", "value1");

        System.out.println(cb.toString(true));
        System.out.println(cb.renderJavascript());
    }

    @Test
    public void testGetLabel2() {
        JQUICheckBoxGroup<?> cb = new JQUICheckBoxGroup<>();
        cb.addCheckBox(new JQUICheckBox("checkbox"));
        JQUIRadioButtonGroup rb = new JQUIRadioButtonGroup<>();
        rb.addRadioButton(new JQUIRadioButton("radioButton"));

        System.out.println(cb.toString(true));
        System.out.println(cb.renderJavascript());
    }
}
