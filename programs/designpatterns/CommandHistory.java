package designpatterns;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Command pattern supporting execute, undo, and redo operations on a text buffer.
 */
public class CommandHistory {

    public interface Command {
        void execute();
        void undo();
    }

    public static class TextBuffer {
        private final StringBuilder content = new StringBuilder();

        public void append(String text) { content.append(text); }

        public void deleteLast(int count) {
            int start = Math.max(0, content.length() - count);
            content.delete(start, content.length());
        }

        public String getText() { return content.toString(); }
    }

    public static class AppendCommand implements Command {
        private final TextBuffer buffer;
        private final String text;

        public AppendCommand(TextBuffer buffer, String text) {
            this.buffer = buffer;
            this.text = text;
        }

        @Override public void execute() { buffer.append(text); }
        @Override public void undo() { buffer.deleteLast(text.length()); }
    }

    private final Deque<Command> undoStack = new ArrayDeque<>();
    private final Deque<Command> redoStack = new ArrayDeque<>();

    public void execute(Command cmd) {
        cmd.execute();
        undoStack.push(cmd);
        redoStack.clear();
    }

    public boolean undo() {
        if (undoStack.isEmpty()) return false;
        Command cmd = undoStack.pop();
        cmd.undo();
        redoStack.push(cmd);
        return true;
    }

    public boolean redo() {
        if (redoStack.isEmpty()) return false;
        Command cmd = redoStack.pop();
        cmd.execute();
        undoStack.push(cmd);
        return true;
    }

    public static void main(String[] args) {
        TextBuffer buf = new TextBuffer();
        CommandHistory history = new CommandHistory();
        history.execute(new AppendCommand(buf, "Hello "));
        history.execute(new AppendCommand(buf, "World"));
        history.undo();
        history.redo();
        System.out.println("Buffer: \"" + buf.getText() + "\"");
    }
}
