import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        sc.nextLine();  

        for (int i = 0; i < t; i++) {
            String line = sc.nextLine();
            while (line.trim().isEmpty()) {   
                line = sc.nextLine();
            }

            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int j = 0; j < line.length(); j++) {
                char c = line.charAt(j);

                if (Character.isLetterOrDigit(c)) {
                    c = Character.toLowerCase(c);
                    stack.push(c);
                    queue.add(c);
                }
            }

            boolean isPalindrome = true;
            while (!stack.isEmpty()) {
                char fromStack = stack.pop();
                char fromQueue = queue.remove();

                if (fromStack != fromQueue) {
                    isPalindrome = false;
                    break;
                }
            }

            if (isPalindrome) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}
