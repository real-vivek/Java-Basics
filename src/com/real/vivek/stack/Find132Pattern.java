package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/score-of-parentheses/description/
public class Find132Pattern {

    public boolean find132pattern(int[] nums) {
        int[] minSoFar = new int[nums.length];
        minSoFar[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < minSoFar[i - 1]) {
                minSoFar[i] = nums[i];
            } else {
                minSoFar[i] = minSoFar[i - 1];
            }
        }

        // Approach 1 O(n^2): We have minSoFar(i) and we to find j and k values 
        // for (int i = 1; i < nums.length; i++) {
        //     int firstNum = minSoFar[i - 1];
        //     int secondNum = nums[i];
        //     for (int j = i + 1; j < nums.length; j++) {
        //         int thirdNum = nums[j];
        //         if (secondNum > thirdNum && firstNum < thirdNum && firstNum < secondNum) {
        //             return true;
        //         }
        //     }
        // }
        // return false;

        // Approach 2 O(n): We have minSoFar(i) and we to find j from 2nd last index and maintain k values in stack called possibleKVals
        Stack<Integer> possibleKVals = new Stack<>();
        possibleKVals.push(nums[nums.length - 1]);
        for (int i = nums.length - 2; i > 0; i--) {
            int firstNum = minSoFar[i - 1];
            int possibleSecondNum = nums[i];
            // Removing elements from possibleKVals stack smaller than firstNum
            while (!possibleKVals.isEmpty() && firstNum >= possibleKVals.peek()) {
                possibleKVals.pop();
            }
            // possibleKVals.peek() is greater than firstNum(checked implicity) and smaller than possibleSecondNum
            if (!possibleKVals.isEmpty() && possibleSecondNum > possibleKVals.peek()) { // We don't check firstNum<secondNum because we check firstNum with possibleKVal
                return true;                                                            // And in possibleKVal we have elements greater than k
            }                                                                           // In short: firstNum<possibleKVal<secondNum
            possibleKVals.push(nums[i]); // Every element from last element gets chance to be k and if it is smaller than i, we pop it in next iteration
        }
        return false;
    }

}
