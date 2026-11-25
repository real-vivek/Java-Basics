package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/largest-rectangle-in-histogram/
public class LAH {

    public static void main(String[] args) {
        int[] heights = { 8, 2, 3, 1, 5, 6, 5, 4, 3, 6 };
        System.out.println(largestRectangleArea(heights));
    }

    public static int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        stack.push(-1);
        // Calculating nsetl and nsetr in 1 loop without using arrays to represent them
        for (int i = 0; i < heights.length; i++) {
            // Doesn't matter if we have <= or < as we will get 1 incorrect ans but will also get 1 correct ans and hence eventually correct area
            // Also the correct area will be greater hence it doesn't matter for incorrect
            // Index:  0, 1, 2, 3, 4, 5, 6, 7, 8, 9
            // Array: [8, 2, 3, 1, 5, 6, 5, 4, 3, 6]
            // When we are at 4(idx=7), we pop 5 at index 6 and get nsetr=4(idx=7) and nsetl=5[idx=4](nsetl is incorrect here as correct nsetl is 1); hence incorrect area=5*(7-4-1)=>10
            // However, for next 5 at index 4, we pop 5 at index 4 and get nsetr=4(idx=7) and nsetl=1(idx=3); here we get correct nsetl and hence correct area=5*(7-3-1)=>15
            // Thus we eventually get correct area and hence correct maxArea(if maxArea is formed between these duplicate values not  incase of current example)
            while (stack.peek() != -1 && heights[i] < heights[stack.peek()]) {
                int poppedIndex = stack.pop(); // We will be getting nsetl and nsetr for this poppedIndex
                int height = heights[poppedIndex];

                int nsetr = i; // nsetr is element which is popping stack.peek()
                int nsetl = stack.peek(); // nsetl is element which is at stack.peek() after element is popped

                maxArea = Math.max(maxArea, height * (nsetr - nsetl - 1));

            }
            stack.push(i);
        }

        while (stack.peek() != -1) {
            int poppedIndex = stack.pop();
            int height = heights[poppedIndex];

            int nsetr = heights.length; // nsetr is length of heights array as we don't have any element which iscsmaller than current element towards right
            int nsetl = stack.peek(); // nsetl is element which is at stack.peek() after element is popped

            maxArea = Math.max(maxArea, height * (nsetr - nsetl - 1));
        }
        return maxArea;
    }

    // public static int largestRectangleArea(int[] heights) {
    // Stack<Integer> stack = new Stack<>();
    // int[] nsetr = new int[heights.length];
    // int[] nsetl = new int[heights.length];

    // // Calculating nsetl and nsetr in 1 iteration
    // for (int i = 0; i < heights.length; i++) {
    // while (!stack.isEmpty() && heights[i] <= heights[stack.peek()]) {
    // int index = stack.pop();
    // nsetr[index] = i;
    // }
    // if (stack.isEmpty()) {
    // nsetl[i] = -1;
    // } else {
    // nsetl[i] = stack.peek();
    // }
    // stack.push(i);
    // }

    // while (!stack.isEmpty()) {
    // int index = stack.pop();
    // nsetr[index] = heights.length;
    // }
    // System.out.println(Arrays.toString(heights));
    // System.out.println(Arrays.toString(nsetl));
    // System.out.println(Arrays.toString(nsetr));

    // int maxArea = Integer.MIN_VALUE;
    // for (int i = 0; i < heights.length; i++) {
    // int height = heights[i];
    // int width = nsetr[i] - nsetl[i]-1;
    // if (height * width > maxArea) {
    // maxArea = height * width;
    // }
    // }
    // return maxArea;
    // }
}
