package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/min-stack/
class MinStack {

    // Approach 1: Using extra space(stack)
    // Here we use a minValueStack to store all the minimum values so that we can go to previous min value
    // Stack<Integer> stack;
    // Stack<Integer> minValueStack;

    // public MinStack() {
    // stack = new Stack<>();
    // minValueStack = new Stack<>();
    // }

    // public void push(int value) {
    // if (stack.isEmpty() || minValueStack.peek() >= value) { 
    // minValueStack.push(value);
    // }
    // stack.push(value);
    // }

    // public void pop() { //Remember to use .equals, don't use == as it compares address
    // if (minValueStack.peek().equals(stack.peek())) { // We also pop minValueStack when we have same value in stack.peek
    // minValueStack.pop();
    // }
    // stack.pop();
    // }

    // public int top() {
    // return stack.peek();
    // }

    // public int getMin() {
    // return minValueStack.peek();
    // }

    // Approach 2: Using constant space
    // Here we keep a value min which keeps track of current minimum value and we push such a derived value(2 * val - min) in stack which is small than min(so that we can have it as marker)
    // Thus when popping if we see value small than current min we know that it is derived value, the original value is current min and we get prevMin =  2 * min - stack.peek();
    Stack<Long> stack;
    long min;

    public MinStack() {
        stack = new Stack<>();
        min = Integer.MAX_VALUE;
    }

    public void push(int value) {
        long val = (long) value;
        if (stack.isEmpty()) {
            min = val;
            stack.push(val);
            return;
        }
        if (val < min) {
            long derivedVal = 2 * val - min;
            stack.push(derivedVal);
            min = val;
        } else {
            stack.push(val);
        }
    }

    public void pop() {
        if (stack.peek() < min) {
            long prevMin = 2 * min - stack.peek();
            min = prevMin;
        }
        stack.pop();
    }

    public int top() {
        long topValue = stack.peek();
        if (topValue < min) {
            topValue = min;
        }
        return Math.toIntExact(topValue);
    }

    public int getMin() {
        return (int) min;
    }
}
