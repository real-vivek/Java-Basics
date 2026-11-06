package com.real.vivek.linkedlist;

public class ConstructionAndOperations {
    public static void main(String[] args) {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        // After this 3 nodes are created but they are not linked
        // To link these nodes we do following:
        node1.next = node2;
        node2.next = node3;
        // We can get address of next we we know about 1 node
        // System.out.println(node1.next.data); // Data at 2nd Node
        // System.out.println(node1.next.next.data);// Data at 3rd Node

        // LinkedList Operations
        LinkedList linkedList = new LinkedList();
        linkedList.addLast(10);
        linkedList.addLast(20);
        linkedList.addLast(30);
        linkedList.dispaly(); // 10,20,30

        linkedList.removeLast();
        linkedList.dispaly(); // 10,20

        linkedList.addFirst(200);
        linkedList.addFirst(100);
        linkedList.dispaly(); // 100,200,10,20

        linkedList.removeFirst();
        linkedList.removeFirst();
        linkedList.dispaly(); // 10,20

        System.out.println(linkedList.getNodeAt(1).data); // 20

        linkedList.addNodeAt(0, 100);
        linkedList.addNodeAt(3, 200);
        linkedList.addNodeAt(1, 300);
        linkedList.dispaly(); // 100,300,10,20,200
        
        linkedList.removeNodeAt(1);
        linkedList.removeNodeAt(0);
        linkedList.removeNodeAt(linkedList.size - 1);
        linkedList.dispaly(); // 10,20

        linkedList.addLast(30);
        linkedList.addLast(40);
        linkedList.reverseDataIteratively();
        linkedList.dispaly(); // 40,30,20,10
        
        linkedList.addFirst(50);
        linkedList.reverse();
        linkedList.dispaly(); // 10,20,30,40,50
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
