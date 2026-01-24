package ai.ylem.yshell.command;

import ai.ylem.yshell.theme.ThemeStyle;
import ai.ylem.yshell.component.ThemedOutputWriter;
import lombok.RequiredArgsConstructor;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.jline.tui.style.StyleSettings;
import org.springframework.shell.jline.tui.style.ThemeResolver;
import org.springframework.stereotype.Component;

/**
 * ThemeCommands - 主题相关的命令
 *
 * @since 2026/01/19
 **/
@Component
@RequiredArgsConstructor
public class ThemeCommands {

    private final ThemeResolver themeResolver;

    private final ThemeStyle themeStyle;

    private final ThemedOutputWriter themedOutputWriter;

    @Command(name = "theme list", description = "List all available themes",
        help = "Lists all available themes in the application. Usage: theme list")
    public void listThemes(CommandContext ctx) {
        themedOutputWriter.printTitle(ctx, "Available themes:");
        themeResolver.themeNames().forEach(themeName -> {
            AttributedStyle attributedStyle = themeStyle.resolveTag(StyleSettings.TAG_LIST_VALUE,
                themeName);
            String theme = new AttributedString(themeName, attributedStyle).toAnsi();
            themedOutputWriter.println(ctx, "- " + theme);
        });
    }


    @Command(name = "theme preview", description = "Preview theme styles",
        help = "Preview the current theme styles. Usage: theme preview")
    public void previewTheme(CommandContext ctx) {
        AttributedStringBuilder builder = new AttributedStringBuilder();
        builder.append("Title: ").styled(themeStyle.title(), "Hello World!")
            .append("\nValue: ").styled(themeStyle.value(), "This is a value")
            .append("\nList Key: ").styled(themeStyle.listKey(), "Key")
            .append("\nList Value: ").styled(themeStyle.listValue(), "Value")
            .append("\nList Level Info: ").styled(themeStyle.listLevelInfo(), "Info")
            .append("\nList Level Warn: ").styled(themeStyle.listLevelWarn(), "Warn")
            .append("\nList Level Error: ").styled(themeStyle.listLevelError(), "Error")
            .append("\nItem Enabled: ").styled(themeStyle.itemEnabled(), "Enabled")
            .append("\nItem Disabled: ").styled(themeStyle.itemDisabled(), "Disabled")
            .append("\nItem Selected: ").styled(themeStyle.itemSelected(), "Selected")
            .append("\nItem Unselected: ").styled(themeStyle.itemUnselected(), "Unselected")
            .append("\nHighlight: ").styled(themeStyle.highlight(), "Highlight")
            .append("\nBackground: ").styled(themeStyle.background(), "Background")
            .append("\nDialog Background: ")
            .styled(themeStyle.dialogBackground(), "Dialog Background")
            .append("\nButton Background: ")
            .styled(themeStyle.buttonBackground(), "Button Background")
            .append("\nMenubar Background: ")
            .styled(themeStyle.menubarBackground(), "Menubar Background")
            .append("\nStatusbar Background: ")
            .styled(themeStyle.statusbarBackground(), "Statusbar Background")
            .append("\nItem Selector: ").styled(themeStyle.itemSelector(), "Item Selector");
        ctx.outputWriter().println(builder.toAnsi());
    }

}