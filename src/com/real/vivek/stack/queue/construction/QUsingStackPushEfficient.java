package com.real.vivek.stack.queue.construction;

import java.util.Stack;

public class QUsingStackPushEfficient {

    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        // queue=> 10,20,30,40
        System.out.println(queue.peek());// 10
        queue.poll();// pop 10
        System.out.println(queue.peek());// 20
    }

    // Here we are implementing Queue(FIFO) using Stack(LIFO)
    public static class MyQueue {
        Stack<Integer> stack;

        public MyQueue() {
            stack = new Stack<>();
        }
        
        // add implemented in O(1)
        public void add(int val) {
            stack.add(val);
        }

        // pop implemented using O(n)
        public int poll() {
            // Here we create new stack so that we can copy all element of original stack to newStack except last element which is at bottom of stack
            // We then pop last element of stack which is to be returned
            // However, the original stack is empty and newStack has element in reverse order, hence we again push all the element from newStack to originalStack
            Stack<Integer> newStack = new Stack<>();

            while (stack.size() > 1) { // Copying all elements except last element ot newStack as lastElement is to be removed
                int stackTopValue = stack.pop();
                newStack.push(stackTopValue);
            }
            
            int stackLastValue = stack.pop(); // popping lastElement which is to be returned and hence now original stack will be empty

            while (newStack.size() > 0) { // pushing all elements from newStack to original stack
                int newStackTopValue = newStack.pop();
                stack.push(newStackTopValue);
            }

            return stackLastValue;
        }

        public int size() {
            return stack.size();
        }

        // peek implemented using O(n)
        public int peek() {
            Stack<Integer> newStack = new Stack<>();
            while (stack.size() > 1) {
                int stackTopValue = stack.pop();
                newStack.push(stackTopValue);
            }
            int stackLastValue = stack.peek(); // peek method is similar to pop except that we don't pop last element we keep it as is i.e we just peek

            while (newStack.size() > 0) {
                int newStackTopValue = newStack.pop();
                stack.push(newStackTopValue);
            }

            return stackLastValue;
        }

    }

}