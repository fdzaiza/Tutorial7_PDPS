import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            String line = sc.next();

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int j = 0; j < line.length(); j++) {
                char c = line.charAt(j);

                if (Character.isLetter(c)) {
                    stack.push(c);
                } else if (c == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            System.out.print("[ ");
            while (!stack.isEmpty()) {
                System.out.print(stack.pop() + " ");
            }
            System.out.print("] ");

            System.out.print("[ ");
            while (!queue.isEmpty()) {
                System.out.print(queue.remove() + " ");
            }
            System.out.println("]");
        }
    }
}
