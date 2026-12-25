package com.real.vivek.stack;

//https://leetcode.com/problems/valid-parenthesis-string/description/
public class ValidParenthesisWithStar {

    public boolean checkValidString(String s) {
        int min = 0; // this counter assumes that * is )
        int max = 0; // this counter assumes that * is (
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') { // when we encounter ) we increment both min and max
                min++;
                max++;
            } else if (ch == ')') { // when we encounter ) we decrement both min and max
                min--;
                max--;
            } else { // when we encounter * we increment max, but decrement min as max assumes * is ( and min assumes * as )
                max++; 
                min--;
            }
            // If at any point during iteration min<0, it means we have assumed one * as ( instead of empty string hence we see it back to 0
            if (min < 0) {
                min = 0;
            }
            // If at any point during iteration max<0, it means that we have more ) ex: s=))(
            if (max < 0) {
                return false;
            }
        }
        // If after iteration if min!=0, it means we have more ( ex: s= (((**
        return min == 0;
    }

}
