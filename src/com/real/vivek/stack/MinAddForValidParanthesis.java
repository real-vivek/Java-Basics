package com.real.vivek.stack;


//https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/description/
class MinAddForValidParanthesis {

    public static void main(String[] args) {
        String s = "())"; 
        // Here instead of using stack, we simply keep counter which tracks opening and closing bracket
        System.out.println(minAddToMakeValid(s));
    }

    
    // Here we iterate over string and keep a counter opening_bracket_count which we increment when we see '(' and decrement it when we see ')'
    // If we see any place where opening_bracket_count is 0, it means that there is extra ')' present and hence we increment extra_opening_bracket_count
    // Finally we return opening_bracket_count + extra_opening_bracket_count
    public static int minAddToMakeValid(String s) {
        int opening_bracket_count = 0;
        int extra_opening_bracket_count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                opening_bracket_count++;
            } else {
                if (opening_bracket_count == 0) {
                    extra_opening_bracket_count++;
                } else {
                    opening_bracket_count--;
                }
            }
        }
        return opening_bracket_count + extra_opening_bracket_count;
    }

}
