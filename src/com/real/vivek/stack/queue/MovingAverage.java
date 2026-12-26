package com.real.vivek.stack.queue;

import java.util.LinkedList;

//https://www.lintcode.com/problem/642/
public class MovingAverage {

    LinkedList<Integer> queue;
    int windowSize;
    int sum; // tracks sum of elements in window

    public MovingAverage(int size) {
        this.queue = new LinkedList<>();
        this.windowSize = size;
    }

    public double next(int val) {
        queue.addLast(val);
        sum += val;
        if (queue.size() > windowSize) { // pop front if queue size is greater than window size
            queue.removeFirst();
        }
        return sum * 1.0 / queue.size();
    }

}
