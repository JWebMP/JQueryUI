package com.jwebmp.plugins.jqueryui.menu;

import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.base.html.ListItem;
import com.jwebmp.core.base.html.interfaces.children.ListItemChildren;
import com.jwebmp.plugins.jqueryui.menu.interfaces.JQUIMenuChildren;

/**
 * @author GedMarc
 * @version 1.0
 * @since 30 Oct 2015
 */
public class JQUIMenuItem<J extends JQUIMenuItem<J>> extends ListItem<J> implements JQUIMenuChildren {
    /**
     * Constructs a menu item that shows the given text. jQuery UI only turns a list item into a menu item (role, focus,
     * keyboard navigation) when its content is wrapped in an element, so the text is placed in a {@code div} inside the
     * {@code li}, which is the markup the widget documents.
     *
     * @param text the text of the item, null for an empty item
     */
    public JQUIMenuItem(String text) {
        super();
        if (text != null) {
            add(new DivSimple<>().setText(text));
        }
    }

    /**
     * Constructs an empty menu item; add the element that holds its content (a link or a div) to it.
     */
    public JQUIMenuItem() {}
}
