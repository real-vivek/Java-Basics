package com.real.vivek.stack;

import java.util.Arrays;
import java.util.Stack;

//https://leetcode.com/problems/next-greater-element-ii/description/
public class NextGreaterElementToRightCircular {
    public static void main(String[] args) {
        int[] arr = { 1,2,1 };
        System.out.println(Arrays.toString(nextGreaterElements(arr)));
    }

    // Here we iterate over array 2 times so that we elements whose NGTER is found in circular will be populated
    public static int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int[] resArr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) {
                resArr[stack.pop()] = nums[i];
            }
            stack.push(i);
        }
        // We don't populate stack again with indices during second iteration
        for (int i = 0; i < nums.length; i++) {
            while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) {
                resArr[stack.pop()] = nums[i];
            }
        }
        // For remaining elements we haven't found NGETR hence we populate with -1, there can be one or more such similar elements hence while loop
        while (!stack.isEmpty()) {
            resArr[stack.pop()] = -1;
        }
        return resArr;
    }

    // OR
    // public static int[] nextGreaterElements(int[] nums) {
    //     int[] resArr = new int[nums.length];
    //     Stack<Integer> stack = new Stack<>();
    //     for (int i = 0; i < 2 * nums.length; i++) {
    //         while (!stack.isEmpty() && nums[i % nums.length] > nums[stack.peek()]) {
    //             resArr[stack.pop()] = nums[i % nums.length];
    //         }
    //         if (i < nums.length) {
    //             stack.push(i);
    //         }
    //     }
    //     while (!stack.isEmpty()) {
    //         resArr[stack.pop()] = -1;
    //     }
    //     return resArr;
    // }

}
