package gg.ember.client;

import java.util.ArrayList;
import java.util.List;

public final class EmberModules {
    public static final List<Module> ALL = new ArrayList<>();
    public static final Module HUD = add("HUD", "Show FPS and coordinates", true);
    public static final Module CLOCK = add("Clock", "Show a small client clock", false);
    public static final Module BRANDING = add("Branding", "Show Ember branding", true);
    public static final Module MENU_HINTS = add("Menu hints", "Show helpful menu labels", true);

    private EmberModules() {}

    private static Module add(String name, String description, boolean enabled) {
        Module module = new Module(name, description, enabled);
        ALL.add(module);
        return module;
    }

    public static final class Module {
        public final String name;
        public final String description;
        public boolean enabled;

        private Module(String name, String description, boolean enabled) {
            this.name = name;
            this.description = description;
            this.enabled = enabled;
        }
    }
}
