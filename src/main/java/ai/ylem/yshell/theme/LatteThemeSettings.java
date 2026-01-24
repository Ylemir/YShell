package ai.ylem.yshell.theme;

import org.springframework.shell.jline.tui.style.FigureSettings;
import org.springframework.shell.jline.tui.style.SpinnerSettings;
import org.springframework.shell.jline.tui.style.ThemeSettings;

public class LatteThemeSettings extends ThemeSettings {

    public LatteThemeSettings() {
        super(new LatteStyleSettings(), FigureSettings.defaults(), SpinnerSettings.defaults());
    }

}
