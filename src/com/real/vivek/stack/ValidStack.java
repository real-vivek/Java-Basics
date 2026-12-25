package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/validate-stack-sequences/description/
class ValidStack {

    public static void main(String[] args) { 
        int[] pushed = new int[] { 1, 2, 3, 4, 5 };
        int[] popped = new int[] { 4, 5, 3, 2, 1 };
        System.out.println(validateStackSequences(pushed, popped));
    }

    public static boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> stack = new Stack<>();
        int poppedArrIndex = 0;
        // Here we first push elements from pushed array to stack, until we encounter element in popped array
        for (int i = 0; i < pushed.length; i++) {
            // Once we encounter element in popped array same as element on stack top, we pop stack and go to next element in popped array
            while (!stack.isEmpty() && stack.peek() == popped[poppedArrIndex]) {
                stack.pop();
                poppedArrIndex++;
            }
            stack.push(pushed[i]);
        }

        // If any elements remain in stack, we check if they are equal to element in popped array again
        while (!stack.isEmpty() && stack.peek() == popped[poppedArrIndex]) {
            stack.pop();
            poppedArrIndex++;
        }
        // Finally we check if we have iterated thorugh all elements of popped array
        return poppedArrIndex == pushed.length; // here we can also check: stack.isEmpty()
    }

}
