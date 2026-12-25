package com.real.vivek.stack;

import java.util.Stack;

//https://leetcode.com/problems/asteroid-collision/
public class AsteroidCollision {

    // Here we push in stack if asteroid is positive and handle different scenarios when asteroid is negative
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < asteroids.length; i++) {
            if (asteroids[i] > 0) {
                stack.push(asteroids[i]);
            } else {
                boolean canPush = true;
                while (!stack.isEmpty() && stack.peek() > 0) {
                    if (Math.abs(asteroids[i]) < stack.peek()) { // when asteroid is -ve and magnitude is small than stack peek we don't push
                        canPush = false;
                        break;
                    } else if (!stack.isEmpty() && Math.abs(asteroids[i]) > stack.peek()) { // when asteroid is -ve and magnitude is greater than stack peek we pop
                        stack.pop();
                    } else if (Math.abs(asteroids[i]) == stack.peek()) { // // when asteroid is -ve and magnitude is same we pop and don't push
                        canPush = false;
                        stack.pop();
                        break;
                    }
                }
                if (canPush) {
                    stack.push(asteroids[i]);
                }
            }
        }
        // Inserting from last index in array as stack has FIFO
        int[] resArr = new int[stack.size()];
        for (int i = resArr.length - 1; i >= 0; i--) {
            resArr[i] = stack.pop();
        }
        return resArr;
    }

}
