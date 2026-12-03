import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int tc = 0; tc < t; tc++) {
            String line = sc.hasNextLine() ? sc.nextLine() : "";
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (Character.isLetter(ch)) {
                    stack.push(ch);                 // letter -> push onto stack
                } else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());     // pop, then enqueue
                    }
                }
            }

            StringBuilder sb = new StringBuilder();

            // Stack content: printed from top to bottom
            sb.append("[ ");
            while (!stack.isEmpty()) {
                sb.append(stack.pop()).append(" ");
            }
            sb.append("] ");

            // Queue content: printed from front to back
            sb.append("[ ");
            while (!queue.isEmpty()) {
                sb.append(queue.remove()).append(" ");
            }
            sb.append("]");

            System.out.println(sb);
        }
        sc.close();
    }
}
