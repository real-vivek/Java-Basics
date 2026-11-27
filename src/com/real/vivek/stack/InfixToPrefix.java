package com.real.vivek.stack;

import java.util.Stack;

//https://www.geeksforgeeks.org/problems/infix-to-prefix-notation/1
public class InfixToPrefix {

  public static void main(String[] args) {
    String exp = "h^m^q^(7-4)";
    System.out.println(infixToPrefix(exp));
  }

  static String infixToPrefix(String s) {
    // We insert operands in prefixStack and operators in operatorStack so that we can easily perform operations
    // We can perform prefix operation by popping 1 element from operatorStack and corresponding 2 elements from prefixStack
    // And then do concatination: operator+operand1+operand2    
    Stack<String> operatorStack = new Stack<>();
    Stack<String> prefixStack = new Stack<>();


    for (int i = 0; i < s.length(); i++) {
      char ch = s.charAt(i);
      // If current character is alphabet or digit insert in postfixStack
      if (Character.isAlphabetic(ch) || Character.isDigit(ch)) {
        prefixStack.push(ch + "");
      } else if (ch == '(') {
        operatorStack.push(ch + "");
      } else if (ch == ')') {
        // If we have operator as ')', then we perform operation till we find '(' as brackets have highest priority and they need to be evaluated first
        // For us to perform operation, we will pop 2 operands, pop 1 operator and do: operator+operand1+operand2
        while (!operatorStack.isEmpty() && ch != '^' &&
            !operatorStack.peek().equals("(")) {
          String value2 = prefixStack.pop();
          String value1 = prefixStack.pop();
          String operator = operatorStack.pop();
          String ans = operator + value1 + value2;
          prefixStack.push(ans);
        }
        operatorStack.pop(); // pop '('
      } else {
        // If we have operator as current element, then we check priority of that operator
        // If priority of operator on stack's peek is greater than current element operator, we will pop 2 operands, pop 1 operator and do: operator+operand1+operand2
        while (!operatorStack.isEmpty() && ch != '^' && !operatorStack.peek().equals("(") &&
            priority(ch + "") <= priority(operatorStack.peek())) {
          String value2 = prefixStack.pop();
          String value1 = prefixStack.pop();
          String operator = operatorStack.pop();
          String ans = operator + value1 + value2;
          prefixStack.push(ans);
        }
        operatorStack.push(ch + "");
      }
    }

    // If we have non empty operatorStack, we still have some operations to do
    while (!operatorStack.isEmpty()) {
      String value2 = prefixStack.pop();
      String value1 = prefixStack.pop();
      String operator = operatorStack.pop();
      String ans = operator + value1 + value2;
      prefixStack.push(ans);
    }

    return prefixStack.pop();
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
