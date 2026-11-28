package com.real.vivek.recursion;

// Steps:
//1. Set expectation: pD(5) will print 5,4,3,2,1
//2. Set assumption: pD(4) will print 4,3,2,1
//3. Go from assumption to expectations: print(5) and the call pD(4)
//4. Generalize: pD(n)= print(n) and the call pD(n-1)
//5. Dry run to find edge case: Here if we don't stop we will keep making calls and eventually will get Stack Overflow exception
//   but we want to print till 1, hence once we are at 0, we can return without printing and when coming down the stack as all the lines in method are executed;
//   all methods will be popped 
public class PrintDecreasing {
    public static void main(String[] args) {
        printDecreasing(5);
    }

    public static void printDecreasing(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        printDecreasing(n - 1);
    }
}
