package com.real.vivek.stack;

//https://leetcode.com/problems/remove-outermost-parentheses/description/
class RemoveOutermostParanthesis {

    public static void main(String[] args) {
        String s = "(()())(())";
        System.out.println(removeOuterParentheses(s));
        // String s = "()()"; here output will be "" as we have everthing in string as outer paranthesis
    }

    // From observation we see that we have outter paranthesis '(' when we have count=0(i.e. at start and when we have balance opening and closing params)
    // And we have outter paranthesis ')' when we have count=1 i.e. before making count 0
    // Hence we append all other characters except character in these 2 conditions
    public static String removeOuterParentheses(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                if (count != 0) {
                    sb.append("(");
                }
                count++;
            } else {
                if (count != 1) {
                    sb.append(")");
                }
                count--;
            }
        }
        return sb.toString();
    }

}
