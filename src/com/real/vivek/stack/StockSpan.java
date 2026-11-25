package com.real.vivek.stack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import java.util.stream.Collectors;

//https://www.geeksforgeeks.org/problems/stock-span-problem-1587115621/1
//https://leetcode.com/problems/online-stock-span/description/
public class StockSpan {

    public ArrayList<Integer> calculateSpan(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        int[] resArr = new int[arr.length];
        // Calculating ngetl using new approach where we start from same direction but use indices
        for (int i = 0; i < arr.length; i++) {
            while (!stack.isEmpty() && arr[i] >= arr[stack.peek()]) {
                stack.pop();
            }
            if (stack.isEmpty()) {
                resArr[i] = -1;
            } else {
                resArr[i] = stack.peek();
            }
            stack.push(i);
        }

        // Stock span = index-ngetl
        for (int i = 0; i < resArr.length; i++) {
            if (resArr[i] == -1) {
                resArr[i] = i + 1;
            } else {
                resArr[i] = i - resArr[i];
            }
        }

        return Arrays.stream(resArr).boxed().collect(
                Collectors.toCollection(ArrayList::new));
    }

    //Solution for online stock span
    int day;
    Stack<Pair> stack;

    public StockSpan() {
        stack = new Stack<>();
    }

    public int next(int price) {
        while (!stack.isEmpty() && price >= stack.peek().price) {
            stack.pop();
        }
        Pair p = new Pair(this.day, price);
        int result;
        if (stack.isEmpty()) {
            result = this.day + 1;
        } else {
            result = this.day - stack.peek().day;
        }
        this.day++;
        stack.push(p);
        return result;
    }

    class Pair {
        int day;
        int price;

        Pair(int day, int price) {
            this.day = day;
            this.price = price;
        }
    }

}
