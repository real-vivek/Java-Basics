package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/valid-parentheses/description/
public class ValidParenthesis {

    public static void main(String[] args) {
        String str = "()]";
        if (str.length() == 1) {
            System.out.println("Parenthesis are Invalid");
            return;
        }
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch); // insert opening brackets
            } else if (ch == ')') {
                if (stack.isEmpty() || (stack.peek() != '(')) {
                    System.out.println("Parenthesis are Invalid");
                    return;
                }
                stack.pop(); // pop (
            } else if (ch == ']') {
                if (stack.isEmpty() || stack.peek() != '[') {
                    System.out.println("Parenthesis are Invalid");
                    return;
                }
                stack.pop(); // pop [
            } else if (ch == '}') {
                if (stack.isEmpty() || stack.peek() != '{') {
                    System.out.println("Parenthesis are Invalid");
                    return;
                }
                stack.pop(); // pop {
            }
        }
        if (!stack.isEmpty()) {
            System.out.println("Parenthesis are Invalid");
            return;
        } else {
            System.out.println("Parenthesis are Valid");
            ;
        }
    }

}
