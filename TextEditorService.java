import java.util.ArrayDeque;
import java.util.Deque;

public class TextEditorService {

    private StringBuilder currentText;
    private Deque<String> undoStack;
    private Deque<String> redoStack;

    public TextEditorService() {
        currentText = new StringBuilder();
        undoStack = new ArrayDeque<>();
        redoStack = new ArrayDeque<>();
    }

    public void typeText(String input) {
        currentText.append(input);
        undoStack.push(input);
        redoStack.clear();
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        String lastAction = undoStack.pop();
        int start = currentText.length() - lastAction.length();
        currentText.delete(start, currentText.length());
        redoStack.push(lastAction);
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }

        String lastAction = redoStack.pop();
        currentText.append(lastAction);
        undoStack.push(lastAction);
    }

    public String getText() {
        return currentText.toString();
    }
}
