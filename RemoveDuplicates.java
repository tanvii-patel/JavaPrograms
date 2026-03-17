import java.util.Stack;

public class RemoveDuplicates {

    public static String removeDuplicates(String s) {

        Stack<Character> stack = new Stack<>();

        for(char c : s.toCharArray()) {

            if(!stack.isEmpty() && stack.peek() == c) {
                stack.pop(); // remove duplicate
            } else {
                stack.push(c);
            }
        }

        StringBuilder result = new StringBuilder();

        for(char c : stack) {
            result.append(c);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String str = "abbaca";
        System.out.println(removeDuplicates(str));
    }
}