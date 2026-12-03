import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    // Keutamaan operator: * dan / lebih tinggi daripada + dan -.
    private static int precedence(String op) {
        if (op.equals("*") || op.equals("/")) {
            return 2;
        }
        return 1;
    }

    // Tukar ungkapan infix kepada postfix (RPN) menggunakan stack operator.
    public static String toPostfix(String expression) {
        Stack<String> operators = new Stack<String>();
        StringBuilder output = new StringBuilder();
        String[] tokens = expression.replace('\u2013', '-').trim().split("\\s+");

        for (String token : tokens) {
            if (token.length() == 0) {
                continue;
            }

            if (token.matches("\\d+")) {
                output.append(token).append(" ");
            } else if (token.equals("(")) {
                operators.push(token);
            } else if (token.equals(")")) {
                while (!operators.isEmpty() && !operators.peek().equals("(")) {
                    output.append(operators.pop()).append(" ");
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Missing '('.");
                }
                operators.pop(); // Buang '('
            } else if (isOperator(token)) {
                while (!operators.isEmpty() && isOperator(operators.peek())
                        && precedence(operators.peek()) >= precedence(token)) {
                    output.append(operators.pop()).append(" ");
                }
                operators.push(token);
            } else {
                throw new IllegalArgumentException("Invalid token: " + token);
            }
        }

        while (!operators.isEmpty()) {
            String top = operators.pop();
            if (top.equals("(")) {
                throw new IllegalArgumentException("Missing ')'.");
            }
            output.append(top).append(" ");
        }
        return output.toString().trim();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter infix expression (separate with spaces):");
        String expression = input.nextLine();

        try {
            System.out.println(toPostfix(expression));
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
        input.close();
    }
}