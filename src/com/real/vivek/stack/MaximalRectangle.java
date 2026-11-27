package com.real.vivek.stack;

import java.util.Arrays;
import java.util.Stack;

//https://leetcode.com/problems/largest-rectangle-in-histogram/
public class MaximalRectangle {

    public static void main(String[] args) {
        char[][] matrix = { 
            { '1', '0', '1', '1', '1' }, 
            { '0', '1', '0', '1', '0' }, 
            { '1', '1', '0', '1', '1' },
            { '1', '1', '0', '1', '1' }, 
            { '0', '1', '1', '1', '1' } 
        };
        System.out.println("Max Area of 2D-Matrix: " + maximalRectangle(matrix));
    }

    // We divide the 2D array into matrix.length number of 1D array and find Largest Area Of Histogram(LAH) for that 1D array
    // We compare LAH of 1D arrays to get maxArea
    public static int maximalRectangle(char[][] matrix) {
        int maxAreaOf2DArr = Integer.MIN_VALUE;
        // Height counter for measuring max height of histogram
        for (int height = 0; height < matrix.length; height++) {
            // create a new array to represent bar charts in histogram
            int[] rowArr = new int[matrix[0].length];

            // Populate elements in rowArr by iterating over each column from bottom to top
            // We iterate from bottom to top because of following reasons: 
            // 1. If we encounter '0' at start(bottom) itself then we don't want to proceed calculating height of bar
            // 2. If we encounter '0' when going from bottom to top, we want to stop increasing height(ex: check last rows middle column in our example matrix=>1,0,0,0,1)
            // If we start from bottom 1 and start iterating, at col=3 itself we encounter 0 and we want to stop increasing height of bar and return height as 1
            // The calculation for height of 1(which is at start) is already considered in 1st rowArr so no need to worry about that
            for (int row = 0; row < matrix[0].length; row++) {
                int arrVal = 0;
                for (int col = height; col >= 0; col--) {
                    // If we have element as 1 then we increment height of bar
                    if (matrix[col][row] == '1') {
                        arrVal = arrVal + (matrix[col][row] - '0');
                    } else { // If we enounter 0 anywhere we stop increasing height of bar
                        break;
                    }
                }
                rowArr[row] = arrVal;
            }
            // Find LAH for rowArr
            int area = largestAreaOfArray(rowArr);
            System.out.println("Max area of: " + Arrays.toString(rowArr) + " is: " + area);
            // Compare the area of each 1D rowArr with maxArea
            maxAreaOf2DArr = Math.max(maxAreaOf2DArr, area);
        }
        return maxAreaOf2DArr;
    }

    public static int largestAreaOfArray(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int maxArea = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            while (stack.peek() != -1 && arr[i] < arr[stack.peek()]) {
                int poppedIndex = stack.pop();
                int height = arr[poppedIndex];
                int nsetr = i;
                int nsetl = stack.peek();
                int areaOfPoppedElement = height * (nsetr - nsetl - 1);
                maxArea = Math.max(maxArea, areaOfPoppedElement);
            }
            stack.push(i);
        }
        while (stack.peek() != -1) {
            int poppedIndex = stack.pop();
            int height = arr[poppedIndex];
            int nsetr = arr.length;
            int nsetl = stack.peek();
            int areaOfPoppedElement = height * (nsetr - nsetl - 1);
            maxArea = Math.max(maxArea, areaOfPoppedElement);
        }
        return maxArea;
    }

}
