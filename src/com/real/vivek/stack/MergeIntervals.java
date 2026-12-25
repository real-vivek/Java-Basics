package com.real.vivek.stack;

import java.util.Arrays;
import java.util.Stack;

//https://leetcode.com/problems/merge-intervals/description/
public class MergeIntervals {

    public static void main(String[] args) {
        int[][] intervals = new int[][] { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 7, 15 }, { 15, 18 } };
        System.out.println(Arrays.deepToString(intervals));
        System.out.println(Arrays.deepToString(merge(intervals)));
    }

    static class Pair {
        int startTime;
        int endTime;

        Pair(int startTime, int endTime) {
            this.startTime = startTime;
            this.endTime = endTime;
        }
    }

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (interval1, interval2) -> interval1[0] - interval2[0]); // sort in ascending order according to startTime

        Stack<Pair> stack = new Stack<>();
        for (int i = 0; i < intervals.length; i++) {
            Pair currentInterval = new Pair(intervals[i][0], intervals[i][1]);

            // If endTime of Pair in stack's top is greater that startTime of current interval, we pop top interval in stack and change endTime of current interval
            if (!stack.isEmpty() && stack.peek().endTime >= currentInterval.startTime) {
                Pair prev = stack.pop();
                currentInterval.startTime = prev.startTime;
                currentInterval.endTime = Math.max(currentInterval.endTime, prev.endTime);
                stack.push(currentInterval);
            } else {
                stack.push(currentInterval);
            }
        }

        // Populate result array from stack
        int[][] res = new int[stack.size()][2];
        for (int i = 0; i < res.length; i++) {
            Pair topInterval = stack.pop();
            res[i][0] = topInterval.startTime;
            res[i][1] = topInterval.endTime;
        }

        // The result array will be reversed as we populated it using stack hence we reverse it
        for (int i = 0; i < res.length / 2; i++) {
            int[] temp = res[i];
            res[i] = res[res.length - 1 - i];
            res[res.length - 1 - i] = temp;
        }

        return res;
    }
}
