package ai.ylem.yshell.theme;

import org.springframework.shell.jline.tui.style.StyleSettings;

/**
 * Base class for Catppuccin themes with common style definitions
 */
public abstract class CatppuccinStyleSettings extends StyleSettings {

    // Common color constants that will be defined in subclasses
    protected String ROSEWATER;
    protected String FLAMINGO;
    protected String PINK;
    protected String MAUVE;
    protected String RED;
    protected String MAROON;
    protected String PEACH;
    protected String YELLOW;
    protected String GREEN;
    protected String TEAL;
    protected String SKY;
    protected String SAPPHIRE;
    protected String BLUE;
    protected String LAVENDER;
    protected String TEXT;
    protected String SUBTEXT1;
    protected String SUBTEXT0;
    protected String OVERLAY2;
    protected String OVERLAY1;
    protected String OVERLAY0;
    protected String SURFACE2;
    protected String SURFACE1;
    protected String SURFACE0;
    protected String BASE;
    protected String MANTLE;
    protected String CRUST;

    @Override
    public String title() {
        return "bold,fg-rgb:" + MAUVE;
    }

    @Override
    public String value() {
        return "fg-rgb:" + BLUE;
    }

    @Override
    public String listKey() {
        return "fg-rgb:" + LAVENDER;
    }

    @Override
    public String listValue() {
        return "bold,fg-rgb:" + TEAL;
    }

    @Override
    public String listLevelInfo() {
        return "fg-rgb:" + GREEN;
    }

    @Override
    public String listLevelWarn() {
        return "fg-rgb:" + YELLOW;
    }

    @Override
    public String listLevelError() {
        return "fg-rgb:" + RED;
    }

    @Override
    public String itemEnabled() {
        return "bold,fg-rgb:" + TEXT;
    }

    @Override
    public String itemDisabled() {
        return "faint,fg-rgb:" + OVERLAY0;
    }

    @Override
    public String itemSelected() {
        return "fg-rgb:" + GREEN;
    }

    @Override
    public String itemUnselected() {
        return "fg-rgb:" + SUBTEXT0;
    }

    @Override
    public String itemSelector() {
        return "bold,fg-rgb:" + SAPPHIRE;
    }

    @Override
    public String highlight() {
        return "bold,fg-rgb:" + PEACH;
    }

    @Override
    public String background() {
        return "bg-rgb:" + BASE;
    }

    @Override
    public String dialogBackground() {
        return "bg-rgb:" + SURFACE0;
    }

    @Override
    public String buttonBackground() {
        return "bg-rgb:" + SURFACE1;
    }

    @Override
    public String menubarBackground() {
        return "bg-rgb:" + MANTLE;
    }

    @Override
    public String statusbarBackground() {
        return "bg-rgb:" + CRUST;
    }
}

