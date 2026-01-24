package ai.ylem.yshell.theme;

import lombok.RequiredArgsConstructor;
import org.jline.utils.AttributedStyle;
import org.springframework.shell.jline.tui.style.StyleSettings;
import org.springframework.shell.jline.tui.style.ThemeResolver;
import org.springframework.stereotype.Component;

/**
 * ThemeStyle
 *
 * @since 2026/01/19
 **/
@Component
@RequiredArgsConstructor
public class ThemeStyle {

    private final ThemeResolver themeResolver;

    /**
     * 解析指定的样式标签
     *
     * @param tag 样式标签
     * @return 解析后的样式
     */
    public AttributedStyle resolveTag(String tag) {
        return themeResolver.resolveStyle(themeResolver.resolveStyleTag(tag));
    }

    /**
     * 解析指定的样式标签
     *
     * @param tag   标签
     * @param theme 主题
     * @return {@link AttributedStyle }
     */
    public AttributedStyle resolveTag(String tag, String theme) {
        return themeResolver.resolveStyle(themeResolver.resolveStyleTag(tag, theme));
    }

    /**
     * 标题样式 - 通常用于显示标题文本，如页面标题、对话框标题等
     *
     * @return 标题样式
     */
    public AttributedStyle title() {
        return resolveTag(StyleSettings.TAG_TITLE);
    }

    /**
     * 值样式 - 通常用于显示数据值，如配置项的值、列表项的值等
     *
     * @return 值样式
     */
    public AttributedStyle value() {
        return resolveTag(StyleSettings.TAG_VALUE);
    }

    /**
     * 列表键样式 - 用于显示列表项的键名部分
     *
     * @return 列表键样式
     */
    public AttributedStyle listKey() {
        return resolveTag(StyleSettings.TAG_LIST_KEY);
    }

    /**
     * 列表值样式 - 用于显示列表项的值部分
     *
     * @return 列表值样式
     */
    public AttributedStyle listValue() {
        return resolveTag(StyleSettings.TAG_LIST_VALUE);
    }

    /**
     * 信息级别样式 - 用于显示信息级别的消息
     *
     * @return 信息级别样式
     */
    public AttributedStyle listLevelInfo() {
        return resolveTag(StyleSettings.TAG_LEVEL_INFO);
    }

    /**
     * 警告级别样式 - 用于显示警告级别的消息
     *
     * @return 警告级别样式
     */
    public AttributedStyle listLevelWarn() {
        return resolveTag(StyleSettings.TAG_LEVEL_WARN);
    }

    /**
     * 错误级别样式 - 用于显示错误级别的消息
     *
     * @return 错误级别样式
     */
    public AttributedStyle listLevelError() {
        return resolveTag(StyleSettings.TAG_LEVEL_ERROR);
    }

    /**
     * 启用项样式 - 用于显示启用状态的菜单项或选项
     *
     * @return 启用项样式
     */
    public AttributedStyle itemEnabled() {
        return resolveTag(StyleSettings.TAG_ITEM_ENABLED);
    }

    /**
     * 禁用项样式 - 用于显示禁用状态的菜单项或选项
     *
     * @return 禁用项样式
     */
    public AttributedStyle itemDisabled() {
        return resolveTag(StyleSettings.TAG_ITEM_DISABLED);
    }

    /**
     * 已选中项样式 - 用于显示已选中的菜单项或选项
     *
     * @return 已选中项样式
     */
    public AttributedStyle itemSelected() {
        return resolveTag(StyleSettings.TAG_ITEM_SELECTED);
    }

    /**
     * 未选中项样式 - 用于显示未选中的菜单项或选项
     *
     * @return 未选中项样式
     */
    public AttributedStyle itemUnselected() {
        return resolveTag(StyleSettings.TAG_ITEM_UNSELECTED);
    }

    /**
     * 选择器样式 - 用于显示选择器指示符，如复选框或单选按钮前的符号
     *
     * @return 选择器样式
     */
    public AttributedStyle itemSelector() {
        return resolveTag(StyleSettings.TAG_ITEM_SELECTOR);
    }

    /**
     * 高亮样式 - 用于突出显示重要文本内容
     *
     * @return 高亮样式
     */
    public AttributedStyle highlight() {
        return resolveTag(StyleSettings.TAG_HIGHLIGHT);
    }

    /**
     * 背景样式 - 用于设置整体背景
     *
     * @return 背景样式
     */
    public AttributedStyle background() {
        return resolveTag(StyleSettings.TAG_BACKGROUND);
    }

    /**
     * 对话框背景样式 - 用于设置对话框的背景
     *
     * @return 对话框背景样式
     */
    public AttributedStyle dialogBackground() {
        return resolveTag(StyleSettings.TAG_DIALOG_BACKGROUND);
    }

    /**
     * 按钮背景样式 - 用于设置按钮的背景
     *
     * @return 按钮背景样式
     */
    public AttributedStyle buttonBackground() {
        return resolveTag(StyleSettings.TAG_BUTTON_BACKGROUND);
    }

    /**
     * 菜单栏背景样式 - 用于设置菜单栏的背景
     *
     * @return 菜单栏背景样式
     */
    public AttributedStyle menubarBackground() {
        return resolveTag(StyleSettings.TAG_MENUBAR_BACKGROUND);
    }

    /**
     * 状态栏背景样式 - 用于设置状态栏的背景
     *
     * @return 状态栏背景样式
     */
    public AttributedStyle statusbarBackground() {
        return resolveTag(StyleSettings.TAG_STATUSBAR_BACKGROUND);
    }

}