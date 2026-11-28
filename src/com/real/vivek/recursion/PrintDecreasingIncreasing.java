package com.real.vivek.recursion;

// Steps:
//1. Set expectation: pDI(5) will print 5,4,3,2,1,2,3,4,5
//2. Set assumption: pDI(4) will print 4,3,2,1,2,3,4
//3. Go from assumption to expectations: print(5), call pDI(4) and then again print 5
//4. Generalize: pDI(n)= print(n), call pDI(n-1) and then again print(n)
//5. Dry run to find edge case: Here if we don't stop we will keep making calls and eventually will get Stack Overflow exception
//   but we want to print till 1, hence once we are at 0, we can return without printing and when coming down the stack as all the lines in method are executed;
//   all methods will be popped 
//   Here work(printing to console) is done both times, when going up the stack and when coming down the stack
public class PrintDecreasingIncreasing {
    public static void main(String[] args) {
        printDecreasingIncreasing(5);
    }

    public static void printDecreasingIncreasing(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);            
        printDecreasingIncreasing(n - 1);
        System.out.println(n);
    }
}
