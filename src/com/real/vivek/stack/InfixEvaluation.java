package com.real.vivek.stack;

import java.util.Stack;

//https://www.geeksforgeeks.org/problems/fun-with-expresions2523/1
public class InfixEvaluation {

  public static void main(String[] args) {
    String[] arr = { "10", "*", "20", "+", "10" };
    System.out.println(evaluateInfix(arr));
  }

  public static int evaluateInfix(String[] arr) {
    // We insert operands in operandStack and operators in operatorStack so that we can easily perform operations
    // We can perform operation by popping 1 element from operatorStack and corresponding 2 elements from operandStack
    Stack<String> operatorStack = new Stack<>();
    Stack<String> operandStack = new Stack<>();

    // Looping over arr or expression and inserting in respective stack
    for (int i = 0; i < arr.length; i++) {
      // Check if we have curr element as operand and insert in operandStack
      if (!arr[i].equals("/") && !arr[i].equals("*") && !arr[i].equals("+") &&
          !arr[i].equals("-") && !arr[i].equals("^")) {
        operandStack.push(arr[i]);
      } else {
        // If we have operator as current element, then we check priority of that operator
        // If priority of operator on stack's peek is greater than current element operator, we will pop 2 operands, pop 1 operator and evaluate operation
        // Associativity of ^ operation is from right to left, hence we don't evaluate operation ^, we evaluate ^ at last when iterating to check empty stack
        // Because when checking empty stack, the ^ at right most side will be evaluated 1st thus respecting associativity of ^
        while (!operatorStack.isEmpty() && !arr[i].equals("^") && priority(arr[i]) <= priority(operatorStack.peek())) {
          // If we have exp=> a+b, b will be at top of stack and hence 1st element to be popped is value2
          String value2 = operandStack.pop();
          String value1 = operandStack.pop();
          int ans = evlauate(value1, value2, operatorStack.pop());
          operandStack.push(ans + "");
        }
        operatorStack.push(arr[i]);
      }
    }

    // If we have non empty operatorStack, we still have some operations to do
    while (!operatorStack.isEmpty()) {
      String value2 = operandStack.pop();
      String value1 = operandStack.pop();
      int ans = evlauate(value1, value2, operatorStack.pop());
      operandStack.push(ans + "");
    }

    return Integer.parseInt(operandStack.pop());
  }

  // Method to check priority of an operator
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

  // Method to evaluate an operation given 2 operands and 1 operator
  public static int evlauate(String operand1, String operand2, String operator) {
    if (operator.equals("/")) {
      return Integer.parseInt(operand1) / Integer.parseInt(operand2);
    } else if (operator.equals("*")) {
      return Integer.parseInt(operand1) * Integer.parseInt(operand2);
    } else if (operator.equals("+")) {
      return Integer.parseInt(operand1) + Integer.parseInt(operand2);
    } else if (operator.equals("-")) {
      return Integer.parseInt(operand1) - Integer.parseInt(operand2);
    } else if (operator.equals("^")) {
      return (int) Math.pow(Integer.parseInt(operand1), Integer.parseInt(operand2));
    } else {
      return Integer.MIN_VALUE;
    }
  }
}
