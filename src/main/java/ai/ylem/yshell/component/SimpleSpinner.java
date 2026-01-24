package ai.ylem.yshell.component;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jline.terminal.Terminal;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.jline.utils.Display;
import org.springframework.shell.jline.tui.component.view.control.Spinner;

/**
 * 可重用的Spinner动画工具类 提供多种风格的加载动画效果，并支持手动控制开始和结束
 */
public class SimpleSpinner {

    private final Terminal terminal;
    private final String message;
    private final String[] frames;
    private final int delayMillis;
    private volatile boolean running = false;
    private volatile Thread animationThread = null;
    private final AtomicBoolean cancelled = new AtomicBoolean(false);

    public SimpleSpinner(Terminal terminal, String message) {
        this(terminal, message, Spinner.DOTS1, 100);
    }

    public SimpleSpinner(Terminal terminal, String message, String[] frames, int delayMillis) {
        this.terminal = terminal;
        this.message = message;
        this.frames = frames;
        this.delayMillis = delayMillis;
    }

    /**
     * 启动Spinner动画
     */
    public void start() {
        if (running) {
            return;
        }

        running = true;
        cancelled.set(false);
        animationThread = new Thread(this::animate);
        animationThread.setDaemon(true); // 设置为守护线程
        animationThread.start();
    }

    /**
     * 停止Spinner动画
     */
    public void stop() {
        if (!running) {
            return; // 没有在运行
        }

        cancelled.set(true);
        running = false;

        if (animationThread != null && animationThread.isAlive()) {
            try {
                animationThread.join(1000); // 最多等待1秒让线程结束
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                animationThread.interrupt();
            }
        }

        // 清除显示
        try {
            Display display = new Display(terminal, false);
            display.clear();
        } catch (Exception e) {
            // 忽略清除显示时的异常
        }
    }

    /**
     * 检查Spinner是否正在运行
     */
    public boolean isRunning() {
        return running;
    }

    private void animate() {
        Display display = null;
        try {
            display = new Display(terminal, false);
            display.resize(terminal.getHeight(), terminal.getWidth());

            int frameIndex = 0;

            while (running && !cancelled.get()) {
                AttributedString line = new AttributedStringBuilder().append("\n")
                    .style(AttributedStyle.DEFAULT.foreground(AttributedStyle.CYAN).bold())
                    .append(frames[frameIndex]).append(" ").append(message).append(" ")
                    .toAttributedString();
                display.update(Collections.singletonList(line), 0);
                frameIndex = (frameIndex + 1) % frames.length;
                Thread.sleep(delayMillis);
            }
        } catch (Exception e) {
        } finally {
            if (display != null) {
                display.clear();
            }
            running = false;
        }
    }
}
