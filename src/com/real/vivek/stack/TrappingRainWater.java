package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/trapping-rain-water/
public class TrappingRainWater {

    // For us to trap water we need left and right wall and the small wall will decide how much water will be trapped
    // Approach 1: Using 2 arrays: maxSoFarRight and maxSoFarLeft and then get min of the 2 for each index and subtract height to get water thatn can be trapped    
    // public int trap(int[] height) {

    //     int[] maxSoFarRight = new int[height.length];
    //     int[] maxSoFarLeft = new int[height.length];

    //     maxSoFarLeft[0] = 0;
    //     maxSoFarRight[height.length - 1] = 0;

    //     for (int i = 1; i < height.length; i++) {
    //         maxSoFarLeft[i] = Math.max(maxSoFarLeft[i - 1], height[i - 1]);
    //     }

    //     for (int i = height.length - 2; i >= 0; i--) {
    //         maxSoFarRight[i] = Math.max(maxSoFarRight[i + 1], height[i + 1]);
    //     }

    //     int[] resArr = new int[height.length];
    //     for (int i = 0; i < height.length; i++) {
    //         resArr[i] = Math.min(maxSoFarLeft[i], maxSoFarRight[i]);
    //         resArr[i] = resArr[i] - height[i];
    //     }
    //     int result = 0;
    //     for (int i = 0; i < resArr.length; i++) {
    //         if (resArr[i] > 0) {
    //             result += resArr[i];
    //         }
    //     }
    //     return result;
    // }


    // Approach 2: Using stack we find greater element than stack top, we pop and get right wall(element which popped) and left wall which is index of element at top
    // public int trap(int[] height) {
    //     Stack<Integer> stack = new Stack<>();
    //     int allowedWater = 0;
    //     for (int i = 0; i < height.length; i++) {
    //         while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
    //             int poppedIndex = stack.pop();
    //             if (!stack.isEmpty()) {
    //                 int rightWall = height[i];
    //                 int leftWall = height[stack.peek()];
    //                 int allowedHeight = Math.min(leftWall, rightWall) - height[poppedIndex];
    //                 int width = i - stack.peek() - 1;
    //                 allowedWater += (allowedHeight * width);
    //             }

    //         }
    //         stack.push(i);
    //     }
    //     return allowedWater;
    // }


    // Approach 3: Using 2 pointers left and right to track indices and 2 pointers leftMax and rightMax to track left and right wall
    // We only consider wall which is smaller, thus if leftMax<rightMax then we calculate water that can be trapped on leftWall else we calculate water that can be trapped on rightWall
    public int trap(int[] height) {
        int leftMax = height[0];
        int rightMax = height[height.length - 1];
        int allowedWater = 0;
        int leftIndex = 0;
        int rightIndex = height.length - 1;
        while (leftIndex < rightIndex) {
            if (leftMax < rightMax) {
                int heightAllowed = leftMax - height[leftIndex];
                allowedWater += heightAllowed;
                leftIndex++;
                leftMax = Math.max(leftMax, height[leftIndex]);
            } else {
                int heightAllowed = rightMax - height[rightIndex];
                allowedWater += heightAllowed;
                rightIndex--;
                rightMax = Math.max(rightMax, height[rightIndex]);
            }
        }

        return allowedWater;
    }

}
