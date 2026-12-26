package com.real.vivek.stack.queue;

import java.util.LinkedList;

//https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/
public class ShortestSubArraySumAtLeastK {

    // We create a prefixSum array with sum of all elements upto an index
    // With help of this prefix array and a queue, we can find the sum of elements between 2 indices and compare with k
    public int shortestSubarray(int[] nums, int k) {
        long[] prefixSum = new long[nums.length];
        prefixSum[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }
        LinkedList<Integer> dequeue = new LinkedList<>();
        int maxLen = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (prefixSum[i] >= k) {
                maxLen = Math.min(maxLen, i + 1);
            }
            // This is to shorten length of subArray
            while (!dequeue.isEmpty() && prefixSum[i] - prefixSum[dequeue.getFirst()] >= k) {
                maxLen = Math.min(maxLen, i - dequeue.getFirst());
                dequeue.removeFirst();
            }
            // This is to remove -ve element
            while (!dequeue.isEmpty() && prefixSum[dequeue.getLast()] >= prefixSum[i]) {
                dequeue.removeLast();
            }
            dequeue.addLast(i);
        }
        return maxLen == Integer.MAX_VALUE ? -1 : maxLen;
    }

}
