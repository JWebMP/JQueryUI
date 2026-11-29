package com.jwebmp.plugins.jqueryui.implementations;

import com.guicedee.client.services.config.IGuiceScanModuleExclusions;
import com.guicedee.client.services.config.IGuiceScanJarExclusions;
import java.util.LinkedHashSet;
import java.util.Set;

/** SPI services and direct resource access do not require scanning this library. */
public class JQueryUIExclusionsModule
        implements IGuiceScanModuleExclusions<JQueryUIExclusionsModule>,
                IGuiceScanJarExclusions<JQueryUIExclusionsModule> {
    @Override
    public Set<String> excludeModules() {
        return Set.of("com.jwebmp.plugins.jqueryui");
    }

    @Override
    public Set<String> excludeJars() {
        Set<String> jars = new LinkedHashSet<>();
        jars.add("jquery-ui.jar");
        for (int digit = 0; digit <= 9; digit++) jars.add("jquery-ui-" + digit + "*.jar");
        return jars;
    }
}
