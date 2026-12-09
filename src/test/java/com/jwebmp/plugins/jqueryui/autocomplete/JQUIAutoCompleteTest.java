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
package com.jwebmp.plugins.jqueryui.autocomplete;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class JQUIAutoCompleteTest {

    public JQUIAutoCompleteTest() {}

    @Test
    public void testStrucure() {
        JQUIAutoComplete ac = new JQUIAutoComplete("autocomplete");
        ac.setID("id");
        ac.getLabel().setID("label");
        ac.getInput().setID("input");
        ac.getOptions().addOption("option 1");
        ac.getInput().setID("id");
        Assertions.assertEquals(
                "<div class=\"ui-widget\" id=\"id\">\n"
                        + "\t<label for=\"id\" id=\"label\">autocomplete</label>\n"
                        + "\t<input id=\"id\" name=\"id\" type=\"text\"/>\n"
                        + "</div>",
                ac.toString(true));
    }

    @Test
    public void testSourceBasic() {
        JQUIAutoComplete ac = new JQUIAutoComplete("autocomplete");
        ac.setID("id");
        ac.getLabel().setID("label");
        ac.getInput().setID("input");
        ac.getOptions().addOption("option 1");
        ac.toString(true);
        System.out.println(ac.renderJavascript().toString());
        String expected = "$(\"#input\").autocomplete({\n" + "  \"source\" : [{\n" + "  \"label\" : \"option 1\"\n"
                + "}]\n" + "});\n";
        String rendered = ac.renderJavascript().toString();
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testSourceCategories() {
        JQUIAutoComplete ac = new JQUIAutoComplete("autocomplete");
        ac.setID("id");
        ac.getLabel().setID("label");
        ac.getInput().setID("input");
        ac.getOptions().addOption("option 1", "value1", "category1");
        System.out.println(ac.renderJavascript().toString());

        String expected = "$(\"#input\").autocomplete({\n" + "  \"source\" : [{\n"
                + "  \"category\" : \"category1\",\n"
                + "  \"label\" : \"option 1\",\n"
                + "  \"value\" : \"value1\"\n"
                + "}]\n"
                + "});\n";
        String rendered = ac.renderJavascript().toString();

        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    public void testSourceDataUrl() {
        JQUIAutoComplete ac = new JQUIAutoComplete("autocomplete");
        ac.setID("id");
        ac.getLabel().setID("label");
        ac.getInput().setID("input");
        ac.getOptions().setAjax(true, ac);
        ac.getOptions().addOption("option 1", "value1", "category1");
        System.out.println(ac.renderJavascript().toString());

        String expected = "$(\"#input\").autocomplete({\n" + "  \"source\" : jqueryUiAutoComplete\n" + "});\n";
        String rendered = ac.renderJavascript().toString();

        // super.writeValuesToFile(expected, rendered);
        Assertions.assertEquals(expected, rendered);
    }

    @Test
    void getInput() {}
}
