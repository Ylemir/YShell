package ai.ylem.yshell.component;

import ai.ylem.yshell.theme.ThemeStyle;
import lombok.RequiredArgsConstructor;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.springframework.shell.core.command.CommandContext;
import org.springframework.stereotype.Component;

/**
 * ThemedOutputWriter - 封装了主题样式的输出工具 便于在各处统一使用主题样式输出内容
 *
 * @since 2026/01/25
 */
@Component
@RequiredArgsConstructor
public class ThemedOutputWriter {

    private final ThemeStyle themeStyle;

    /**
     * 输出普通文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void println(CommandContext ctx, String text) {
        ctx.outputWriter().println(text);
    }

    /**
     * 输出标题样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printTitle(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.title())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出值样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printValue(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.value())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出列表键样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printListKey(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.listKey())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出列表值样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printListValue(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.listValue())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出信息级别样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printInfo(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.listLevelInfo())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出警告级别样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printWarning(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.listLevelWarn())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出错误级别样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printError(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.listLevelError())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出启用项样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printItemEnabled(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.itemEnabled())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出禁用项样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printItemDisabled(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.itemDisabled())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出已选中项样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printItemSelected(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.itemSelected())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出未选中项样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printItemUnselected(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.itemUnselected())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出高亮样式文本
     *
     * @param ctx  命令上下文
     * @param text 要输出的文本
     */
    public void printHighlight(CommandContext ctx, String text) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(themeStyle.highlight())
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

    /**
     * 输出带有特定样式的文本
     *
     * @param ctx   命令上下文
     * @param text  要输出的文本
     * @param style 要应用的样式
     */
    public void printStyled(CommandContext ctx, String text, AttributedStyle style) {
        AttributedString styledText = new AttributedStringBuilder()
            .style(style)
            .append(text)
            .toAttributedString();
        ctx.outputWriter().println(styledText.toAnsi());
    }

}