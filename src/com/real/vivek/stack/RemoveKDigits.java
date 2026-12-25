package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/remove-k-digits/description/
public class RemoveKDigits {

    // We push elements in stack and pop when we see a digit ins stack greater than current digit as that digit would be of more value
    // Ex: 1432219 Here removing 4 from num would be beinficial as it has more place value than removing 1 as removing 4 results in: 132219
    // Whereas removing 1 would result in 432219
    public String removeKdigits(String num, int k) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < num.length(); i++) {
            int digit = num.charAt(i) - '0';
            while (!stack.isEmpty() && stack.peek() > digit  && k > 0) {
                stack.pop();
                k--;
            }
            stack.push(digit);
        }

        // To handle scenarios like: 12345, k=1
        // In such scenarios where all prevDigit<currentDigit, we are sure that the greatest digit is last
        while (k > 0) {
            stack.pop();
            k--;
        }

        StringBuilder result = new StringBuilder();
        
        while (stack.size() > 0) {
            result.append(stack.pop());
        }
        // Removing redundant 0s Ex: num=10200, o/p should be 200 not 0200
        // result StringBuffer has 0020 so we remove/delete 0 until we encounter non-zero digit
        int j = result.length() - 1;
        while (j >= 0 && result.charAt(j) == '0') {
            result.deleteCharAt(j);
            j--;
        }
        System.out.println(result);
        // We don't reverse first and then remove 0s because removing from front will need shifting as compared to removing from last
        // Ex: removing 0s from front of 0200 cost more than removing zeros from last of 0020
        result.reverse();
        return result.isEmpty() ? "0" : result.toString();
    }

}
