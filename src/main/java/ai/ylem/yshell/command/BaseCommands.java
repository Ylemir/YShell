package ai.ylem.yshell.command;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.shell.core.command.annotation.Argument;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.stereotype.Component;
import org.springframework.util.DigestUtils;

/**
 * BaseCommands
 *
 * @since 2026/01/16
 **/
@Component
public class BaseCommands {

    @Command(name = "datetime", description = "Get current time",
        help = "A command that displays the current time. Usage: time")
    public void datetime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println(LocalDateTime.now().format(formatter));
    }

    @Command(name = "md5", description = "获取一段文本的md5值",
        help = "获取一段文本的md5值. Usage: md5 -- <text>")
    public String md5(@Argument(index = 0, description = "文本内容") @NotBlank String text) {
        return DigestUtils.md5DigestAsHex(text.getBytes());
    }

}
