package ai.ylem.yshell.theme;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.shell.jline.tui.style.Theme;

/**
 * ThemeConfig
 *
 * @since 2026/01/19
 **/
@Configuration
public class ThemeConfig {

    @Bean
    public Theme mochaTheme() {
        return Theme.of("dark", new MochaThemeSettings());
    }

    @Bean
    public Theme latteTheme() {
        return Theme.of("light", new LatteThemeSettings());
    }
}
