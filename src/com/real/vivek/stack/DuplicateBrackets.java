package com.real.vivek.stack;

import java.util.Stack;

//https://www.geeksforgeeks.org/dsa/find-expression-duplicate-parenthesis-not/
public class DuplicateBrackets {

    public static void main(String[] args) {
        String str = "((a+(b)))";
        //We use stack because for every closing bracket we want to go back and check if there is a corresponding closing bracket
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ')') {
                if (stack.peek() == '(') { //If we encounter closing bracket and have '(' then it is duplicate bracket as it is not enclosing character
                    System.out.println("There are duplicate parenthsis!");
                    return;
                }
                while (!stack.isEmpty() && stack.peek() != '(') { //If we encounter closing bracket and have character, then we pop till we find opening bracket
                    stack.pop();
                }
                stack.pop();// And then pop the opening brakcet '(' i.e. here we are poping opening bracket corresponding to closing bracket
                //The last opening bracket should be poped first as it is the corresponding one to our closing bracket and hence we use stack here(Last In First Out)
            } else {
                stack.push(str.charAt(i)); //If we encounter any other character other than ')' we push it to stack
            }
        }
        if (!stack.isEmpty()) {
            System.out.println("There are duplicate parenthsis!");
        } else {
            System.out.println("There are no duplicate parenthsis!");
        }
    }

}
