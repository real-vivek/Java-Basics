package com.real.vivek.stack.construction;

//https://www.geeksforgeeks.org/problems/implement-two-stacks-in-an-array/1
public class TwoStackInArray {
    // Here we keep to pointers 1 at start of array and 1 at arr.length 
    // These pointers represent topElement of each stack
    class TwoStacks {
        int[] arr = new int[100];
        int size = 100;
        int top1, top2;

        TwoStacks() {
            top1 = -1;
            top2 = arr.length;
        }

        void push1(int x) {
            // Insert the given element at the top of the first stack
            if (top2 == top1 + 1) { // overflow condition
                return;
            }
            top1++;
            arr[top1] = x;
        }

        void push2(int x) {
            // Insert the given element at the top of the second stack
            if (top2 == top1 + 1) { // overflow condition
                return;
            }
            top2--;
            arr[top2] = x;
        }

        int pop1() {
            // Remove and return the top element of the first stack
            // Return -1 if the stack is empty
            if (top1 == -1) {
                return -1;
            }
            int element = arr[top1];
            top1--;
            return element;
        }

        int pop2() {
            // Remove and return the top element of the second stack
            // Return -1 if the stack is empty
            if (top2 == arr.length) {
                return -1;
            }
            int element = arr[top2];
            top2++;
            return element;
        }

        int size1() {
            return top1;
        }

        int size2() {
            return arr.length - top2;
        }
    }

}