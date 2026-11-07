package com.real.vivek.linkedlist;

//https://leetcode.com/problems/middle-of-the-linked-list/description/
public class MiddleNodeInLL {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        linkedList.addLast(10);
        linkedList.addLast(20);
        linkedList.addLast(30);
        linkedList.addLast(40);
        linkedList.addLast(50);
        linkedList.addLast(60);

        linkedList.dispaly(); // 10,20,30,40,50,60

        // When size of LL is even, we have 2 options either to get 2nd middle element i.e. 40
        Node firstMiddleNode = findSecondMiddleNode(linkedList);
        System.out.println(firstMiddleNode.data);

        // Or to get 1st middle element i.e. 30
        // We mostly get the first middle element
        Node secondMiddleNode = findFirstMiddleNode(linkedList);
        System.out.println(secondMiddleNode.data);

    }

    // Finding middleNode using tortoise and hare algorithm
    // Here we have 2 pointers slow and fast
    // Slow pointer moves 1 step and fast moves 2 steps hence when fast pointer reaches end, slow pointer will be at mid
    private static Node findSecondMiddleNode(LinkedList ll) {
        Node slow = ll.head;
        Node fast = ll.head;
        // Here fast==null will be hit when we have even sized list and fast.next==null will be hit when we have odd sized list
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Here we find the 1st middle element in LL
    // Only difference between finding second middle element and 1st middle element is that for finding first middle we stop 1 step before
    // Also we don't need to check if fast is null because if we check if fast.next!=null and fast.next.next!=null then, 
    // we won't encounter any condition where fast is null because initally as well head is not null
    private static Node findFirstMiddleNode(LinkedList ll) {
        Node slow = ll.head;
        Node fast = ll.head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}

class Node {
    int data;
    Node next;

    Node() {
    }

    Node(int data) {
        this.data = data;
    }

    Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }

}

// In linkedlist we don't deal with Node as it is at granular level, i.e. we reuse already present Node class
class LinkedList {

    Node head; // represents 1st element in LL
    Node tail; // represents last element in LL
    int size; // represents size of LL

    // When thinking about methods in LL, we think about following 3 scenarios:
    // 1. size=0 i.e. head==null
    // 2. size=1 i.e. head==tail
    // 3. size>1 i.e. we have n no. of nodes in LL

    // 1. addLast: This method adds a node to the last element of LL
    public void addLast(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else if (head == tail) {
            tail.next = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        this.size++;
    }

    // 2. removeLast: This method removes the last node of LL
    public void removeLast() {
        if (head == null) {
            System.out.println("No element in LL!!");
            return;
        } else if (head == tail) {
            head = null;
            tail = null;
        } else {
            Node secondLastNode = head;
            // Iterating until we get 2nd last node
            while (secondLastNode.next != tail) {
                secondLastNode = secondLastNode.next;
            }
            secondLastNode.next = null; // removing link between 2nd last and last node
            tail = secondLastNode; // shifting tail
            // After this as last node doesn't have any reference, it will be garbage collected
        }
        this.size--;
    }

    // 3. addFirst: This method adds a node as first element in LL
    public void addFirst(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else if (head == tail) { // Here we can have else bloc as else if and else have same code
            newNode.next = head;
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        this.size++;
    }

    // 4. removeFirst: This method removes the first node of LL
    public void removeFirst() {
        if (head == null) {
            System.out.println("No element in LL!!");
            return;
        } else if (head == tail) {
            head = null;
            tail = null;
        } else {
            // Getting 2nd Node and then pointing head to that 2nd Node
            Node headsNextNode = head.next;
            head = headsNextNode;
            // After this as there is no pointer on previous head, it will be garbage collected even though previous heads next is still pointing to new head
            // When GC collects previous head, it will automatically delete all properties thus breaking link between previous head and new head
        }
        this.size--;
    }

    // 5. getNodeAt: This method gets Node at given index in LL
    public Node getNodeAt(int index) {
        // Check for invalid index
        if (index < 0 || index >= size) {
            System.out.println("Invalid Index!!");
            return null;
        }
        int tempIndex = index;// Storing index value in a temporary variable so that original value is not lost
        Node tempNode = head;
        while (tempIndex != 0) {
            tempNode = tempNode.next;
            tempIndex--;
        }
        return tempNode;
    }

    // 6. addNodeAt: This method adds a node at given index
    public void addNodeAt(int index, int val) {
        if (index < 0 || index > size) {
            System.out.println("Invalid Index!!");
            return;
        }
        // Handling edge cases
        if (index == 0) {
            addFirst(val);
        } else if (index == size) {
            addLast(val);
        } else {
            Node newNode = new Node(val);
            Node prevNode = getNodeAt(index - 1);
            Node nextNode = getNodeAt(index); // Node at index now will be next node
            prevNode.next = newNode;
            newNode.next = nextNode;
            this.size++;
        }
    }

    // 7. removeNodeAt: This method removes node at given index
    public void removeNodeAt(int index) {
        if (index < 0 || index >= size) {
            System.out.println("Invalid Index!!");
            return;
        }
        // Handling edge cases
        if (index == 0) {
            removeFirst();
        } else if (index == size - 1) {
            removeLast();
        } else {
            Node prevNode = getNodeAt(index - 1);
            Node nextNode = getNodeAt(index + 1); // Node at index+1 now will be next node
            prevNode.next = nextNode;
            // After this node at index will be collected by GC
            this.size--;
        }
    }

    // 8. display: This method displays all elements in LL
    public void dispaly() {
        Node tempNode = head;
        while (tempNode != null) {
            System.out.print(tempNode.data + ", ");
            tempNode = tempNode.next;
        }
        System.out.println();
    }

    // 9. reverseDataIteratively: This method reverses the LL using indices
    public void reverseDataIteratively() {
        int left = 0;
        int right = size - 1;
        while (left < right) {
            Node leftNode = getNodeAt(left);
            Node rightNode = getNodeAt(right);
            int temp = leftNode.data;
            leftNode.data = rightNode.data;
            rightNode.data = temp;
            left++;
            right--;
        }
    }

    // 10. reverse: This method reverses the LL by reversing the addresses
    public void reverse() {
        Node prevHead = head;
        Node prevNode = null;
        Node currNode = head;
        while (currNode != null) {
            Node nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
        }
        head = prevNode;
        tail = prevHead;
    }
}
