package com.real.vivek.stack.queue;

import java.util.LinkedList;

//https://leetcode.com/problems/number-of-recent-calls/
public class RecentCall {

    // We insert in queue and then check for elements which in queue which are less than t-3000 and pop them from front and return queue size
    class RecentCounter {
        LinkedList<Integer> queue;

        public RecentCounter() {
            queue = new LinkedList<>();
        }

        public int ping(int t) {
            queue.addLast(t);
            while (queue.getFirst() < t - 3000) {
                queue.removeFirst();
            }
            return queue.size();
        }
    }
}
