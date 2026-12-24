import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        // Write your solution here.
        // Determine if s (containing only '(', ')', '{', '}', '[', ']') is
        // validly matched and nested. Print "true" or "false".
        Deque<Character> dq = new ArrayDeque<>();
        for(char ch:s.toCharArray()) {
            if(ch =='(' || ch=='{' ||ch=='[') {
                dq.push(ch);
            }else {
                if(dq.isEmpty() || dq.peek() != getValidParenthesis(ch)) {
                    break;
                }
                dq.pop();
            }
        }
        System.out.print(dq.isEmpty());
    }
    public static char getValidParenthesis(char ch) {
        if(ch == ')') return '(';
        else if(ch=='}') return '{';
        else return '[';
    }
}
