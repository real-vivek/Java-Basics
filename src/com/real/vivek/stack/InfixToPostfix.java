package com.real.vivek.stack;

import java.util.Stack;

//https://www.geeksforgeeks.org/problems/infix-to-postfix-1587115620/1
public class InfixToPostfix {

  public static void main(String[] args) {
    String exp = "h^m^q^(7-4)";
    System.out.println(infixToPrefix(exp));
  }

  static String infixToPrefix(String s) {
    // We insert operands in postfixStack and operators in operatorStack so that we can easily perform operations
    // We can perform prefix operation by popping 1 element from operatorStack and corresponding 2 elements from postfixStack
    // And then do concatination: operand1+operand2+operator
    Stack<String> operatorStack = new Stack<>();
    Stack<String> postfixStack = new Stack<>();


    for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      
      // If current character is alphabet or digit insert in postfixStack
      if (Character.isAlphabetic(ch) || Character.isDigit(ch)) {
        postfixStack.push(ch + "");
      } else if (ch == '(') { // If current character is '(' insert in operatorStack
        operatorStack.push(ch + "");
      } else if (ch == ')') {
        // If we have operator as ')', then we perform operation till we find '(' as brackets have highest priority and they need to be evaluated first
        // For us to perform operation, we will pop 2 operands, pop 1 operator and do: operand1+operand2+operator
        while (!operatorStack.isEmpty() && !operatorStack.peek().equals("(")) {
          String value2 = postfixStack.pop();
          String value1 = postfixStack.pop();
          String operator = operatorStack.pop();
          String ans = value1 + value2 + operator;
          postfixStack.push(ans);
        }
        operatorStack.pop(); // pop '('
      } else {
        // If we have operator as current element, then we check priority of that operator
        // If priority of operator on stack's peek is greater than current element operator, we will pop 2 operands, pop 1 operator and do: operand1+operand2+operator
        while (!operatorStack.isEmpty() && ch != '^' && !operatorStack.peek().equals("(") &&
            priority(ch + "") <= priority(operatorStack.peek())) {
          // If we have exp=> a+b, b will be at top of stack and hence 1st element to be popped is value 2
          String value2 = postfixStack.pop();
          String value1 = postfixStack.pop();
          String operator = operatorStack.pop();
          String ans = value1 + value2 + operator;
          postfixStack.push(ans);
        }
        operatorStack.push(ch + "");
      }
    }

    // If we have non empty operatorStack, we still have some operations to do
    while (!operatorStack.isEmpty()) {
      String value2 = postfixStack.pop();
      String value1 = postfixStack.pop();
      String operator = operatorStack.pop();
      String ans = value1 + value2 + operator;
      postfixStack.push(ans);
    }

    return postfixStack.pop();
  }

  public static int priority(String operator) {
    if (operator.equals("^")) {
      return 10;
    } else if (operator.equals("/") || operator.equals("*")) {
      return 5;
    } else if (operator.equals("+") || operator.equals("-")) {
      return 3;
    } else {
      return 1;
    }
  }
}
