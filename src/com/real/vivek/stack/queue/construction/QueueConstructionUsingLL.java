package com.real.vivek.stack.queue.construction;

import java.util.LinkedList;

public class QueueConstructionUsingLL {

    // We can implement Queue Using LL as we can add and remove from both ends of LL
    // In following example we have implemented FIFO functionality of queue using LL
    // We have 2 options to implement queue: 
    // 1. Use addLast and removeFirst/getFirst 
    // 2. Use addFirst and the removeLast/getLast 
    public static void main(String[] args) {
        LinkedList<Integer> queue = new LinkedList<>();
        queue.addLast(10); // similar to queue's add function
        queue.addLast(20);
        queue.addLast(30);
        queue.addLast(40);
        System.out.println(queue);

        System.out.println(queue.getFirst()); // similar to queue's peek function
        queue.removeFirst(); // popping first element 10, similar to queue's poll function, we can also use pop() instead of removeFirst()
        System.out.println(queue);
    }

}