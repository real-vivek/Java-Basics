package com.real.vivek.stack.queue.construction;

// Queue follows First In First Out
// Hence we implement add and poll methods such to respect above contract
public class QueueConstructionUsingArray {

    public static class MyQueue {
        int[] data;
        int front; // Represents pointer which points to first element in queue
        int size; // Represents size of queue
        int maxSize = 5;

        public MyQueue() {
            data = new int[maxSize];
            front = 0;
            size = 0;
        }

        public void add(int val) {
            // static queue
            // if (size == maxSize) {
            //     System.out.println("Queue is full!!");
            //     return;
            // }
            // dynamic queue
            if (size == maxSize) {
                resizeData();
            }

            // we want to utilize the full array hence once array is full and size!=maxSize(as we popped some element starting from 0th index because of FIFO),
            // we start inserting from 0th index again till until size!=front+1 or size!=maxSize i.e we insert till queue is full
            int idx = (front + size) % data.length;
            data[idx] = val;
            size++;
        }

        private void resizeData() {
            int[] newData = new int[data.length*2]; // creating new data array which is twice the size
            // We don't copy array the way we copied it when constructing our stack because our logic here is dependent on data.length
            // Thus if data.length changes, we have to redo everything and make queue such that no element is popped hence we also place front at 0 and point data to newData
            for (int i = 0; i < size; i++) {
                int olderIndex = (front + i) % data.length;
                newData[i] = data[olderIndex];
            }
            front = 0;
            data = newData;
        }

        public int poll() {
            if (size == 0) {
                System.out.println("Queue is Empty!!");
                return -1;
            }
            int firstElement = data[front];
            front = (front + 1) % data.length; // for scenarios where front>=data.length-1 so that we can again start popping from 0th index
            size--;
            return firstElement;
        }

        public int size() {
            return size;
        }

        public int peek() {
            if (size == 0) {
                System.out.println("Queue is Empty!!");
                return -1;
            }
            int firstElement = data[front];
            return firstElement;
        }

        public void display() {
            System.out.print("[");
            for (int i = 0; i < size; i++) {
                int idx = (front + i) % data.length;
                System.out.print(data[idx] + ", ");
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {
        MyQueue queue = new MyQueue();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        queue.display();

        queue.poll(); // removing/popping 10

        queue.display();

        System.out.println(queue.peek()); // having a look at new first element(20)
    }

}