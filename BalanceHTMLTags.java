import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {

    // Semak tag <p>, <b>, <i>, <u> seimbang menggunakan stack.
    public static boolean isBalanced(String html) {
        Stack<String> tags = new Stack<String>();
        // Benarkan ruang dalam tag, contohnya "</ p>".
        Pattern pattern = Pattern.compile("<\\s*(/?)\\s*([pbiu])\\s*>", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {
            boolean isClosing = matcher.group(1).equals("/");
            String name = matcher.group(2).toLowerCase();

            if (!isClosing) {
                tags.push(name);
            } else {
                if (tags.isEmpty() || !tags.pop().equals(name)) {
                    return false;
                }
            }
        }
        return tags.isEmpty();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter HTML text:");
        String html = input.nextLine();

        if (isBalanced(html)) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
        input.close();
    }
}