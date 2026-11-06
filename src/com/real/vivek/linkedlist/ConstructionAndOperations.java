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
        System.out.println(node1.next.data); // Data at 2nd Node
        System.out.println(node1.next.next.data);// Data at 3rd Node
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
