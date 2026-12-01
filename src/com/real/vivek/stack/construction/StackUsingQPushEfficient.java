package com.real.vivek.stack.construction;

import java.util.LinkedList;

public class StackUsingQPushEfficient {

    public static void main(String[] args) {
        MyStackUsingQueuePushEfficient stack = new MyStackUsingQueuePushEfficient();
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
    public static class MyStackUsingQueuePushEfficient {
        LinkedList<Integer> data;

        public MyStackUsingQueuePushEfficient() {
            data = new LinkedList<>();
        }

        // push operation is done in O(1)
        public void push(int val) {
            data.addLast(val);
        }

        // pop and peek operation is done in O(n)
        public int pop() {
            if (data.isEmpty()) {
                System.out.println("Stack is Empty!!");
                return -1;
            }
            // Creating new queue 
            LinkedList<Integer> newQueue = new LinkedList<>();
            
            // Copying contents of old queue to newQueue until secondLast element
            while (data.size() > 1) {
                int frontValue = data.removeFirst();
                newQueue.addLast(frontValue);
            }
            
            // Getting last element from queue and returning it simulating pop functionality of Stack(Element which is added last is remove first=>LIFO)
            int stackTopValue = data.removeFirst();
            data = newQueue;
            return stackTopValue;
        }

        // peek method is similar to pop method except the lastElement that we removed should again inserted into the newQueue
        public int peek() {
            if (data.isEmpty()) {
                System.out.println("Stack is Empty!!");
                return -1;
            }
            // Create new queue and copy contents except last element
            LinkedList<Integer> newQueue = new LinkedList<>();
            
            while (data.size() > 1) {
                int frontValue = data.removeFirst();
                newQueue.addLast(frontValue);
            }

            // We popped till secondLast element because we want to get hold of the lastElement and we have only removeFirst method as we have queue
            int stackTopValue = data.removeFirst();
            newQueue.addLast(stackTopValue); // Inserting stackTopValue into newQueue
            data = newQueue;
            return stackTopValue;
        }

        public int size() {
            return data.size();
        }

        // Printing actual stack where last element in LL is top of the stack
        public void display() {
            System.out.println(this.data);
        }
    }

}