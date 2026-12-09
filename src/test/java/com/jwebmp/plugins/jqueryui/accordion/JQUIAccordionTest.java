/*
 * Copyright (C) 2016 GedMarc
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
package com.jwebmp.plugins.jqueryui.accordion;

import com.jwebmp.core.base.html.attributes.HeaderTypes;
import com.jwebmp.core.generics.Direction;
import com.jwebmp.core.htmlbuilder.javascript.events.enumerations.EventTypes;
import com.jwebmp.plugins.easingeffects.JQEasingEffects;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class JQUIAccordionTest {

    public JQUIAccordionTest() {}

    @Test
    public void testDefault() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("id");
        String rendered = accordion.renderJavascript().toString();
        String expected = "$(\"#id\").accordion();\n";
        System.out.println(rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testIcons() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("id");
        accordion.getOptions().getIcons().setHeader("headerIcons");
        accordion.getOptions().getIcons().setActiveHeader("activeHeaderIcons");
        String expected = "$(\"#id\").accordion({\n" + "  \"icons\" : {\n"
                + "    \"activeHeader\" : \"activeHeaderIcons\",\n"
                + "    \"header\" : \"headerIcons\"\n"
                + "  }\n"
                + "});\n"
                + "";
        String rendered = accordion.renderJavascript().toString();
        System.out.println(rendered);

        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testActive() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("id");
        accordion.getOptions().setActive(1);

        String rendered = accordion.renderJavascript().toString();
        String expected = "$(\"#id\").accordion({\n" + "  \"active\" : 1\n" + "});\n";
        System.out.println(rendered);
        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testCollapsible() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("id");
        accordion.getOptions().setCollapsible(true);
        String sss = accordion.renderJavascriptAll().toString();
        System.out.println("ssss : " + sss);
        String rendered = accordion.renderJavascript().toString();
        String expected = "$(\"#id\").accordion({\n" + "  \"collapsible\" : true\n" + "});\n";
        System.out.println(rendered);
        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testAnimate() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("id");
        accordion.getOptions().getAnimate().setDuration(200);
        accordion.getOptions().getAnimate().setDirection(Direction.Vertical);
        accordion.getOptions().getAnimate().setEasing(JQEasingEffects.easeInBack);
        String rendered = accordion.renderJavascript().toString();
        String expected = "$(\"#id\").accordion({\n" + "  \"animate\" : {\n"
                + "    \"direction\" : \"vertical\",\n"
                + "    \"duration\" : 200,\n"
                + "    \"easing\" : \"easeInBack\"\n"
                + "  }\n"
                + "});\n";
        System.out.println(rendered);
        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testEvent() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("id");

        accordion.getOptions().setEvent(EventTypes.mouseOver);

        String rendered = accordion.renderJavascript().toString();
        String expected = "$(\"#id\").accordion({\n" + "  \"event\" : \"mouseover\"\n" + "});\n";
        System.out.println(rendered);
        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testHeader() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("id");

        accordion.getOptions().setHeader(HeaderTypes.H3);

        String rendered = accordion.renderJavascript().toString();
        String expected = "$(\"#id\").accordion({\n" + "  \"header\" : \"h3\"\n" + "});\n";
        System.out.println(rendered);
        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testStructure() {
        JQUIAccordion accordion = new JQUIAccordion<>();
        accordion.setID("id");
        JQUIAccordionContent<?> d1 = new JQUIAccordionContent<>();
        d1.setID("d1");
        JQUIAccordionContent<?> d2 = new JQUIAccordionContent<>();
        d2.setID("d2");
        JQUIAccordionTab<?> tab1 = new JQUIAccordionTab("tab1", d1);
        tab1.getHeader().setID("h1");
        JQUIAccordionTab<?> tab2 = new JQUIAccordionTab("tab2", d2);
        tab2.getHeader().setID("h2");

        accordion.addAccordianTab(tab1);
        accordion.addAccordianTab(tab2);

        accordion.getOptions().setHeader(HeaderTypes.H3);

        String rendered = accordion.toString(true);

        String expected = "<div id=\"id\" jwtype=\"accordion\">\n" + "\t<H3 id=\"h1\">tab1</H3>\n"
                + "\t<div id=\"d1\"></div>\n"
                + "\t<H3 id=\"h2\">tab2</H3>\n"
                + "\t<div id=\"d2\"></div>\n"
                + "</div>";
        System.out.println(rendered);
        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }
}
