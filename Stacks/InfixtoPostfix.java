package Stacks;

import java.util.Stack;

public class InfixtoPostfix {
    static int Pre(char c) {
        switch(c) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return -1;
    }
    public static String infixToPostfix(String str) {
        String res = "";
        Stack<Character> st = new Stack<>();

        for(int i=0;i<str.length();i++) {
            char c = str.charAt(i);

            if(Character.isLetterOrDigit(c)) {
                res = res + c;
            }
            else if(c == '(') {
                st.push(c);
            } else if(c == ')') {
                while(!st.isEmpty() && st.peek() != '(') {
                    res += st.pop();
                
                }
                st.pop();
            } else {
                while(!st.isEmpty() && Pre(c) <= Pre(st.peek())) {
                    res += st.pop();
                }
                st.push(c);
            }
        }
        while(!st.isEmpty()) {
            if(st.peek() == '(') {
                return "Invalid Expression";
            }
            res += st.pop();
        }
        return res;

    }
    public static void main(String[] args) {
        String str = "(p+q)*(m-n)";
        System.out.println(infixToPostfix(str));
    }
}
