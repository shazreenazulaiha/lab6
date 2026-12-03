import java.util.Scanner;
import java.util.Stack;

public class UndoEditor {
    private Stack<String> textStack;  // Perkataan semasa dalam editor.
    private Stack<String> undoStack;  // Perkataan yang telah di-undo.

    public UndoEditor() {
        textStack = new Stack<String>();
        undoStack = new Stack<String>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    // Buang perkataan terakhir. Pulangkan null jika tiada apa untuk di-undo.
    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    private String joinWords(Stack<String> stack) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < stack.size(); i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(stack.get(i));
        }
        return sb.toString();
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(joinWords(undoStack));
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(joinWords(textStack));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();
        System.out.println("Enter words (one per line, type EXIT to finish):");

        while (input.hasNextLine()) {
            String word = input.nextLine().trim();

            if (word.length() == 0) {
                continue;
            }
            if (word.equals("EXIT")) {
                break;
            }
            if (word.equalsIgnoreCase("undo")) {
                if (editor.undo() == null) {
                    System.out.println("Nothing to undo.");
                }
            } else {
                editor.addText(word);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
        input.close();
    }
}