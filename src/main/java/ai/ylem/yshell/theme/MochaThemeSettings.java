package ai.ylem.yshell.theme;

import org.springframework.shell.jline.tui.style.FigureSettings;
import org.springframework.shell.jline.tui.style.SpinnerSettings;
import org.springframework.shell.jline.tui.style.ThemeSettings;

public class MochaThemeSettings extends ThemeSettings {

    public MochaThemeSettings() {
        super(new MochaStyleSettings(), FigureSettings.defaults(), SpinnerSettings.defaults());
    }
}
