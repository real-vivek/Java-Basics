package com.real.vivek.recursion;

// Steps:
//1. Set expectation: pI(5) will print 1,2,3,4,5
//2. Set assumption: pI(4) will print 1,2,3,4
//3. Go from assumption to expectations:  call pI(4) and then print(5)
//4. Generalize: pI(n)= call pI(n-1) and then print(n)
//5. Dry run to find edge case: Here if we don't stop we will keep making calls and eventually will get Stack Overflow exception
//   but we want to print till 5, hence once we are at 0, we can return without printing and when coming down the stack the print statement will be executed;
//   and after executing print statement as lines in the method are executed, stack frame will be remove from stack
//   Here the work(of printing) is done when we are coming down the stack unlike printDecreasing where we do work when going up the stack 
public class PrintIncreasing {
    public static void main(String[] args) {
        printIncreasing(5);
    }

    public static void printIncreasing(int n) {
        if (n == 0) {
            return;
        }
        printIncreasing(n - 1);
        System.out.println(n);
    }
}
