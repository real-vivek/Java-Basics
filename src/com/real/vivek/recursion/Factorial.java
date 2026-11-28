package com.real.vivek.recursion;

// Steps:
//1. Set expectation: fact(5) will evaluate as 5*4*3*2*1
//2. Set assumption: fact(4) will evaluate as 4*3*2*1
//3. Go from assumption to expectations: call fact(4) and get smallAns and then multiply 5 with smallAns
//4. Generalize: fact(n)= call fact(n-1) and get smallAns and then multiply n with smallAns
//5. Dry run to find edge case: Here if we don't stop we will keep making calls and eventually will get Stack Overflow exception
//   but we want to find factorial till 0 and 0!=1, hence once we are at 0, we can return 1 and when coming down the stack ,
//   we get smallAns and calculate actual factorail by doing n*smallAns
public class Factorial {
    public static void main(String[] args) {
        factorial(5);
    }

    static int factorial(int n) {
    if (n == 0) {
      return 1;
    }
    int smallAns = factorial(n - 1);
    return n * smallAns;
  }
}
