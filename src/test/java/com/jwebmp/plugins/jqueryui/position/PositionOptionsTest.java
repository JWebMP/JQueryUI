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

package com.jwebmp.plugins.jqueryui.position;

import com.jwebmp.core.base.html.Div;
import com.jwebmp.plugins.jqueryui.position.enumerations.PositionLocationHorizontal;
import com.jwebmp.plugins.jqueryui.position.enumerations.PositionLocationVertical;
import com.jwebmp.plugins.jqueryui.position.options.PositionOptions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author MMagon
 */
public class PositionOptionsTest {

    public PositionOptionsTest() {}

    /**
     * Test of getMyString method, of class Position.
     */
    @Test
    public void testGetMyString() {
        System.out.println("getMyString");
        Div d = new Div();
        d.setID("of");
        PositionOptions instance = new PositionOptions(
                PositionLocationHorizontal.Left,
                PositionLocationVertical.top,
                PositionLocationHorizontal.Left,
                PositionLocationVertical.top,
                d);
        System.out.println(instance.toString());
        String expResult = "{\n" + "  \"atX\" : \"left\",\n"
                + "  \"atY\" : \"top\",\n"
                + "  \"myX\" : \"left\",\n"
                + "  \"myY\" : \"top\",\n"
                + "  \"of\" : \"#of\"\n"
                + "}"
                + "";
        String result = instance.toString();
        // super.writeValuesToFile(expResult, result);
        assertEquals(expResult, result);
    }
}
