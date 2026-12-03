import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class PalindromePhrase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int tc = 0; tc < t; tc++) {
            String line = sc.hasNextLine() ? sc.nextLine() : "";
            System.out.println(isPalindrome(line) ? "Yes" : "No");
        }
        sc.close();
    }

    static boolean isPalindrome(String s) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        // Keep only letters and digits, ignore case, spaces and punctuation
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                ch = Character.toLowerCase(ch);
                stack.push(ch);   // stack gives the characters in reverse order
                queue.add(ch);    // queue gives the characters in original order
            }
        }

        // Compare front of queue with top of stack
        while (!stack.isEmpty()) {
            if (stack.pop() != queue.remove()) {
                return false;
            }
        }
        return true;
    }
}
