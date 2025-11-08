import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PalindromeChecker {

    public boolean isPalindrome(String input) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        for (char c : input.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                char lowerC = Character.toLowerCase(c);
                stack.push(lowerC);
                queue.add(lowerC);
            }
        }

        while (!queue.isEmpty()) {
            if (queue.poll() != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        PalindromeChecker checker = new PalindromeChecker();

        String[] testStrings = {
            "Able was I ere I saw Elba",
            "racecar",
            "hello",
            "A man, a plan, a canal: Panama",
            "No 'x' in 'Nixon'",
            "12321",
            "12345"
        };

        System.out.println("--- Kiểm tra chuỗi Palindrome ---");
        for (String s : testStrings) {
            boolean result = checker.isPalindrome(s);
            System.out.println("'" + s + "': " + result);
        }
    }
}