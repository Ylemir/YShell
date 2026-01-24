package ai.ylem.yshell.command;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.jline.tui.component.message.ShellMessageBuilder;
import org.springframework.shell.jline.tui.component.view.TerminalUI;
import org.springframework.shell.jline.tui.component.view.TerminalUIBuilder;
import org.springframework.shell.jline.tui.component.view.control.AppView;
import org.springframework.shell.jline.tui.component.view.control.BoxView;
import org.springframework.shell.jline.tui.component.view.control.MenuBarView;
import org.springframework.shell.jline.tui.component.view.control.MenuBarView.MenuBarItem;
import org.springframework.shell.jline.tui.component.view.control.MenuView.MenuItem;
import org.springframework.shell.jline.tui.component.view.control.MenuView.MenuItemCheckStyle;
import org.springframework.shell.jline.tui.component.view.control.StatusBarView;
import org.springframework.shell.jline.tui.component.view.control.StatusBarView.StatusItem;
import org.springframework.shell.jline.tui.component.view.event.EventLoop;
import org.springframework.shell.jline.tui.component.view.event.KeyEvent.Key;
import org.springframework.shell.jline.tui.component.view.screen.Color;
import org.springframework.shell.jline.tui.geom.HorizontalAlign;
import org.springframework.shell.jline.tui.geom.VerticalAlign;

/**
 * UICommands
 *
 * @since 2026/01/18
 **/
// @Component
public class UICommands {

    @Autowired
    TerminalUIBuilder builder;

    @Command
    void app() {
        TerminalUI ui = builder.build();
        MenuBarView menuBarView = MenuBarView.of(MenuBarItem.of("Help", MenuItem.of("Doc",
            MenuItemCheckStyle.NOCHECK)));
        menuBarView.setTitle("MenuBar");
        menuBarView.setShowBorder(true);
        menuBarView.setBorderPadding(2, 2, 2, 2);
        menuBarView.setBackgroundColor(Color.BLUE);
        StatusBarView statusBarView = new StatusBarView(
            List.of(
                StatusItem.of("Status", () -> menuBarView.setBackgroundColor(Color.RED), Key.Y)));
        statusBarView.setBackgroundColor(Color.GREEN);
        BoxView view = new BoxView();
        AppView appView = new AppView(view, menuBarView, statusBarView);
        appView.setTitle("AppView");
        appView.setTitleAlign(HorizontalAlign.CENTER);
        view.setDrawFunction((screen, rect) -> {
            screen.writerBuilder().build()
                .text("Hello World", rect, HorizontalAlign.CENTER, VerticalAlign.CENTER);
            return rect;
        });
        ui.configure(appView);
        ui.setRoot(appView, true);
        EventLoop eventLoop = ui.getEventLoop();
        eventLoop.keyEvents().subscribe(event -> {
            if (event.getPlainKey() == Key.q && event.hasCtrl()) {
                eventLoop.dispatch(ShellMessageBuilder.ofInterrupt());
            }
            if (event.getPlainKey() == Key.r && event.hasCtrl()) {
                view.setDrawFunction((screen, rect) -> {
                    screen.writerBuilder().build()
                        .text("Box View", rect, HorizontalAlign.CENTER, VerticalAlign.CENTER);
                    return rect;
                });
            }
        });
        ui.run();
    }
}
