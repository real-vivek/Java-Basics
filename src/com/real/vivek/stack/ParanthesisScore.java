package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/score-of-parentheses/description/
public class ParanthesisScore {

    public int scoreOfParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') { // Push -1 when we see opening bracket
                stack.push(-1);
            } else {
                if (!stack.isEmpty() && stack.peek() == -1) { // When we see closing bracket and stack top is -1, pop -1 and push 1
                    stack.pop();
                    stack.push(1);
                } else {
                    // When we see closing bracket and stack top is not -1, keep adding elements until stack top is -1
                    // Once done, pop -1 corresponding to the closing bracket and then push 2 times the sum as (A)=> 2*A
                    int sum = 0;
                    while (!stack.isEmpty() && stack.peek() != -1) {
                        sum = sum + stack.pop();
                    }
                    stack.pop();
                    stack.push(2 * sum);
                }
            }
        }
        // Lastly we add all the elements from stack
        // This will also handle cases like str='()()'
        int result = 0;
        while (!stack.isEmpty()) {
            result = result + stack.pop();
        }
        return result;
    }

}
