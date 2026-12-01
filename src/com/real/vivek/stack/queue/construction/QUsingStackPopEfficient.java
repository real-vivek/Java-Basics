package com.real.vivek.stack.queue.construction;

import java.util.Stack;

public class QUsingStackPopEfficient {

    public static void main(String[] args) {
        MyQueueUsingStackPopEfficient queue = new MyQueueUsingStackPopEfficient();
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
    public static class MyQueueUsingStackPopEfficient {
        Stack<Integer> stack;

        public MyQueueUsingStackPopEfficient() {
            stack = new Stack<>();
        }

        // add implemented in O(n)
        public void add(int val) {
            // Here we first copy all elements to temp stack called newStack
            Stack<Integer> newStack = new Stack<>();
            while (stack.size() > 0) {
                newStack.push(stack.pop());
            }
            stack.push(val); // Then we insert our value in stack so that it is last element as we want to implement Last In Last Out

            while (newStack.size() > 0) { // Then we again insert all our values in original stack from temp stack and thus our value is inserted last
                stack.push(newStack.pop());
            }
        }

        // pop implemented using O(1)
        // We pop stack top of stack hence we want to implemented first element inserted to be on top stack and new value at bottom of the stack 
        public int poll() {
            return stack.pop();
        }

        public int size() {
            return stack.size();
        }

        // peek implemented using O(n)
        public int peek() {
            return stack.peek();
        }

    }

}