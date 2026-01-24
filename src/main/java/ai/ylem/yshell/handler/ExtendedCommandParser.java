package ai.ylem.yshell.handler;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Resource;
import java.util.Collections;
import org.jspecify.annotations.NonNull;
import org.springframework.shell.core.command.Command;
import org.springframework.shell.core.command.CommandArgument;
import org.springframework.shell.core.command.CommandRegistry;
import org.springframework.shell.core.command.DefaultCommandParser;
import org.springframework.shell.core.command.ParsedInput;
import org.springframework.stereotype.Component;

/**
 * ExtendedCommandParser
 *
 * @since 2026/01/15
 **/
@Component
public class ExtendedCommandParser extends DefaultCommandParser {

    @Resource
    private CommandRegistry commandRegistry;

    @Override
    @Nonnull
    public ParsedInput parse(@NonNull String input) {
        ParsedInput parsedInput = super.parse(input);
        String commandName = parsedInput.commandName();
        if (!parsedInput.subCommands().isEmpty()) {
            commandName = commandName + " " + String.join(" ", parsedInput.subCommands());
        }

        Command command = commandRegistry.getCommandByName(commandName);
        if (command != null) {
            return parsedInput;
        }

        // 未匹配走默认指令
        return new ParsedInput("chat", parsedInput.subCommands(), parsedInput.options(),
            Collections.singletonList(new CommandArgument(0, input)));
    }
}
