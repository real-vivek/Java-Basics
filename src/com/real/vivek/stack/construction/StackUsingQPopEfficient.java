package com.real.vivek.stack.construction;

import java.util.LinkedList;

public class StackUsingQPopEfficient {

    public static void main(String[] args) {
        MyStackUsingQueuePopEfficient stack = new MyStackUsingQueuePopEfficient();
        stack.push(20);
        stack.push(10);
        stack.push(-5);
        stack.push(11);
        stack.display();
        System.out.println("Removed top element:" + stack.pop());
        System.out.println("New top element:" + stack.peek());
        stack.display();
    }

    // Here we are implementing Stack(LIFO) using Queue(FIFO)
    public static class MyStackUsingQueuePopEfficient {
        LinkedList<Integer> data;

        public MyStackUsingQueuePopEfficient() {
            data = new LinkedList<>();
        }

        // push operation is done in O(n)
        public void push(int val) {
            LinkedList<Integer> newQueue = new LinkedList<>();
            newQueue.addLast(val);// Inserting our new data first in queue so that we can remove it using removeFirst
            // Copying remaining data from old queue to newQueue
            while (data.size() > 0) {
                int frontElement = data.removeFirst();
                newQueue.addLast(frontElement);
            }
            data = newQueue;
        }

        // pop and peek operation is done in O(n)
        public int pop() {
            if (data.isEmpty()) {
                System.out.println("Stack is Empty!!");
                return -1;
            }
            return data.removeFirst();
        }

        // pop and peek operation is done in O(1)
        public int peek() {
            return data.getFirst();
        }

        public int size() {
            return data.size();
        }

        // Printing actual stack where first element in LL is top of the stack
        public void display() {
            System.out.println(this.data);
            // System.out.println(this.data.reversed()); // For better readability we can also print reversed LL, so that last element in LL is top of stack
        }
    }

}