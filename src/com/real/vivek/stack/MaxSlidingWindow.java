package com.real.vivek.stack;

import java.util.Arrays;
import java.util.Stack;

//https://leetcode.com/problems/sliding-window-maximum/description/
public class MaxSlidingWindow {

  public static void main(String[] args) {
    int[] arr = { 1, 3, -1, -3, 5, 3, 6, 7 };
    int k = 4;
    System.out.println(Arrays.toString(maxSlidingWindow(arr, k)));
  }

  public static int[] maxSlidingWindow(int[] nums, int k) {
    int[] resArr = new int[nums.length - k + 1];
    int[] ngetr = evaluateNGETR(nums); // find ngetr

    // answerIdx tracks index of max element in sliding window
    int answerIdx = 0;
    for (int i = 0; i < resArr.length; i++) {
      // This check makes sure that answerIdx is not left behind 
      // If left behind, it will result in us getting ngetr of prev element which is not in our window
      if (answerIdx < i) {
        answerIdx = i;
      }
      // This loop makes sure we our answerIdx doesn't go our of our window
      while (ngetr[answerIdx] < i + k) {
        answerIdx = ngetr[answerIdx];
      }
      resArr[i] = nums[answerIdx];
    }

    return resArr;
  }

  public static int[] evaluateNGETR(int[] arr) {
    int res[] = new int[arr.length];
    Stack<Integer> stack = new Stack<>();
    for (int i = 0; i < arr.length; i++) {
      while (!stack.isEmpty() && arr[i] > arr[stack.peek()]) {
        int index = stack.pop();
        res[index] = i;
      }
      stack.push(i);
    }
    while (!stack.isEmpty()) {
      int index = stack.pop();
      res[index] = arr.length;
    }
    System.out.println(Arrays.toString(arr));
    System.out.println(Arrays.toString(res));
    return res;
  }
}
