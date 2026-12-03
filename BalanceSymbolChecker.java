import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {
    private static final String END_ERROR = "ERROR: no END OF STRING in the expression";

    public static boolean isBalanced(String text) {
        Stack<Character> symbols = new Stack<Character>();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == '(' || ch == '[') {
                symbols.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (symbols.isEmpty()) {
                    return false;
                }
                char open = symbols.pop();
                if ((open == '(' && ch != ')') || (open == '[' && ch != ']')) {
                    return false;
                }
            }
            // Aksara lain diabaikan.
        }
        return symbols.isEmpty();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter expression (end with ;):");
        String text = input.nextLine().trim();

        if (!text.endsWith(";")) {
            System.out.println(END_ERROR);
            input.close();
            return;
        }

        text = text.substring(0, text.length() - 1);
        if (isBalanced(text)) {
            System.out.println("Balance");
        } else {
            System.out.println("Unbalance");
        }
        input.close();
    }
}