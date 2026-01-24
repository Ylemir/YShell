package ai.ylem.yshell.config;

import ai.ylem.yshell.theme.ThemeStyle;
import java.util.Collections;
import org.jline.terminal.Terminal;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.Status;
import org.springframework.boot.system.SystemProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.shell.core.command.ExitStatus;
import org.springframework.shell.core.command.exit.ExitStatusExceptionMapper;
import org.springframework.shell.jline.PromptProvider;
import org.springframework.shell.jline.tui.style.FigureSettings;

@Configuration
public class ShellConfig {

    @Bean
    public PromptProvider promptProvider(ThemeStyle themeStyle) {
        String user = System.getProperty("user.name");
        AttributedStringBuilder builder = new AttributedStringBuilder();
        builder
            .styled(themeStyle.listKey(), user).append(" ")
            .styled(themeStyle.listValue(), FigureSettings.defaults().rightPointingQuotation())
            .append(" ");
        return builder::toAttributedString;
    }

    @Bean
    public ExitStatusExceptionMapper customExceptionMapper() {
        return exception -> {
            System.err.println("Received exception: " + exception.getMessage());
            // For InterruptedException, return a non-exiting status
            if (exception instanceof InterruptedException) {
                return ExitStatus.EXECUTION_ERROR;
            }
            // For other exceptions, return a general error status without exiting shell
            return new ExitStatus(1, exception.getMessage());
        };
    }

    @Bean(destroyMethod = "close")
    public Status statusProvider(Terminal terminal, ThemeStyle themeStyle) {
        Status status = Status.getStatus(terminal);
        status.update(Collections.singletonList(new AttributedStringBuilder()
            .style(themeStyle.menubarBackground())
            .append(SystemProperties.get("user.dir"))
            .append(" | ")
            .style(themeStyle.statusbarBackground())
            .append("Status")
            .toAttributedString()));
        return status;
    }

}

