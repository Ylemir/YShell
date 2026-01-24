package ai.ylem.yshell.config;

import org.jline.keymap.KeyMap;
import org.jline.reader.Binding;
import org.jline.reader.LineReader;
import org.jline.reader.LineReader.Option;
import org.jline.reader.Reference;
import org.jline.reader.Widget;
import org.jline.widget.AutosuggestionWidgets;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.annotation.Configuration;

/**
 * 自定义终端配置
 *
 * @since 2026/01/20
 */
@Configuration
public class TerminalConfig implements BeanPostProcessor {

    @Override
    public @Nullable Object postProcessBeforeInitialization(Object bean, String beanName)
        throws BeansException {
        if (bean instanceof LineReader reader) {
            KeyMap<Binding> keyMap = reader.getKeyMaps().get(LineReader.MAIN);
            // reader.setOpt(Option.DISABLE_HIGHLIGHTER);
            reader.setOpt(Option.CASE_INSENSITIVE);
            reader.setOpt(Option.AUTO_MENU_LIST);

            // QUOTED_INSERT
            Widget widget = startNewLine(reader);
            reader.getWidgets().put("start-new-line", widget);
            keyMap.bind(new Reference("start-new-line"), KeyMap.ctrl('\\'));

            AutosuggestionWidgets autosuggestionWidgets = new AutosuggestionWidgets(reader);
            autosuggestionWidgets.enable();
        }
        return BeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
    }

    private Widget startNewLine(LineReader reader) {
        return () -> {
            String buffer = reader.getBuffer().toString();
            reader.getBuffer().clear();
            reader.getBuffer().write(buffer + "\\\n");
            return true;
        };
    }
}