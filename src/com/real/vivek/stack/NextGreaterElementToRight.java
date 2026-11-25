package com.real.vivek.stack;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElementToRight {
    public static void main(String[] args) {
        int[] arr = { 15, 10, 20, 12, 17, 18, 10, 9, 8, 9, 11 };
        int res[] = new int[arr.length];
        Stack<Integer> stack = new Stack<>();
        // Approach 1: Start from right most element as we have to find next greater element to right
        // In this approach, we already have possible answers in stack and current element used to find answers from these possible answers
        // for (int i = arr.length - 1; i >= 0; i--) {
        // while (!stack.isEmpty() && arr[i] > stack.peek()) {
        // stack.pop();
        // }
        // if (stack.isEmpty()) {
        // res[i] = -1;
        // } else {
        // res[i] = stack.peek();
        // }
        // stack.push(arr[i]);
        // }
        // System.out.println(Arrays.toString(res));

        // Approach 2: Start from left most element(opposite direction) and store indices as we have to find next greater element to right
        // In this approach, we don't have possible anwers in stack, we have indices(questions) whose answer can be element we are iterating
        // The stack stores only increasing elements(as we are popping smaller element), such stack is called monotonic stack
        // We can also fill stack with -1 so that we don't check for empty stack or iterate till stack is empty and thus the while conditions will become: while(stack.peek()!=-1 && arr[i] > arr[stack.peek()])
        for (int i = 0; i < arr.length; i++) {
            while (!stack.isEmpty() && arr[i] > arr[stack.peek()]) {
                int index = stack.pop();
                res[index] = arr[i];
            }
            stack.push(i);
        }
        // The remaining elements in stack don't have any greater element on the right
        // Hence we substitute -1
        while (!stack.isEmpty()) {
            int index = stack.pop();
            res[index] = -1;
        }
        System.out.println(Arrays.toString(res));

        
    }

}
