package com.real.vivek.recursion;

// Steps:
//1. Set expectation: findExponent(30,3) will evaluate 30^3
//2. Set assumption: findExponent(30,1) will evaluate 30^1
//3. Go from assumption to expectations: call findExponent(30,1) and get smallAns which will be 30, once we get 30 as smallAns in frame where pow=3 as pow is odd, we return 30*30*30(smallAns*smallAns*num)
//4. Generalize: findExponent(num,pow)= call findExponent(num,pow/2) and get smallAns;then return smallAns*smallAns if pow is even or else return smallAns*smallAns*num
//5. Dry run to find edge case: Here if we don't stop we will keep making calls and eventually will get Stack Overflow Exception
//   We want to find exponent till 0 and any number raised to 0 is 1, hence once we return 1 when pow=0
public class FindExponentional {
    public static void main(String[] args) {
        System.out.println(reverseExponentiation(5));
    }

    public static int reverseExponentiation(int n) {
    int pow = findReverseNum(n);
    int result = findExponent(n, pow);
    return result;
  }

  static int findExponent(int num, int pow) {
    if (pow == 0) {
      return 1;
    }
    int smallAns = findExponent(num, pow / 2);
    int res = smallAns * smallAns;
    if (pow % 2 == 0) {
      return res;
    } else {
      return res * num;
    }
  }

  static int findReverseNum(int num) {
    int reverseNum = 0;
    while (num != 0) {
      int digit = num % 10;
      reverseNum = reverseNum * 10 + digit;
      num = num / 10;
    }
    return reverseNum;
  }
}
