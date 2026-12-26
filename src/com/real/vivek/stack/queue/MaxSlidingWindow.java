package com.real.vivek.stack.queue;

import java.util.LinkedList;

//https://leetcode.com/problems/sliding-window-maximum/
// We pop from front when we want to maintain window and we pop from last when we want to maintain monotonicity
public class MaxSlidingWindow {

    public int[] maxSlidingWindow(int[] nums, int k) {
        LinkedList<Integer> deque = new LinkedList<>();
        int[] resArr = new int[nums.length - k + 1];
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            // Making sure elements are within window
            if (!deque.isEmpty() && deque.getFirst() <= i - k) {
                deque.removeFirst();
            }
            // Making sure queue remains monotonic
            while (!deque.isEmpty() && nums[deque.getLast()] < nums[i]) {
                deque.removeLast();
            }
            deque.addLast(i);
            if (i >= k - 1) { // check so that first first k elements are in queue
                resArr[j] = nums[deque.getFirst()];
                j++;
            }
        }
        return resArr;
    }

}
