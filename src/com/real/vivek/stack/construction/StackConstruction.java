package com.real.vivek.stack.construction;

//https://www.geeksforgeeks.org/problems/implement-stack-using-array/1
public class StackConstruction {

    public static void main(String[] args) {
        MyStack stack = new MyStack();
        stack.push(20);
        stack.push(10);
        stack.push(-5);
        stack.push(11);
        stack.display();
        System.out.println("Removed top element:" + stack.pop());
        System.out.println("New top element:" + stack.peek());
        stack.display();
    }

    // Stack is Data Structure which follows First In Last Out(FILO)
    // Hence we keep a pointer called tos which points to last element in stack
    // This pointer is initially at -1 when we create stack and moves as we push/pop elements from stack
    public static class MyStack {
        int[] data; // Array to represent stack
        int tos; // Represents pointer to last element in stack(which will be removed 1st)
        int maxSize = 8;
        int size; // Represents size of stack

        public MyStack() {
            this.data = new int[maxSize];
            tos = -1;
            size = tos + 1;
        }

        public void push(int val) {
            // Static Stack
            // if (tos == data.length - 1) {
            // System.out.println("Stack is Full!!");
            // return;
            // }
            // Dynamic Stack
            if (tos == data.length - 1) {
                resizeData();
            }
            tos++;
            data[tos] = val;
        }

        private void resizeData() {
            // Creating new array and copying elements from old array to new array
            // Also moving pointer of data to newData
            int[] newData = new int[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }

        public int pop() {
            if (tos == -1) {
                System.out.println("Stack is Empty!!");
                return -1;
            }
            int topElement = data[tos];
            tos--;
            return topElement;
        }

        public int peek() {
            if (tos == -1) {
                System.out.println("Stack is Empty!!");
                return -1;
            }
            int topElement = data[tos];
            return topElement;
        }

        public int size() {
            return tos + 1;
        }

        // Printing actual stack where last element in array is top of the stack
        public void display() {
            System.out.print("[");
            for (int i = 0; i <= tos; i++) {
                if (data[i] != 0) {
                    System.out.print(data[i] + ", ");
                }
            }
            System.out.println("]");
        }
    }

}