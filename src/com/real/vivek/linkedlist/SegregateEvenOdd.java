package com.real.vivek.linkedlist;

//https://www.geeksforgeeks.org/problems/segregate-even-and-odd-nodes-in-a-linked-list5035/1
public class SegregateEvenOdd {

    Node divide(Node head) {
        // Create 2 dummy lists and 2 pointers to track tail
        Node oddDummy = new Node(-1);
        Node evenDummy = new Node(-1);
        Node oddTail = oddDummy;
        Node evenTail = evenDummy;

        Node curr = head;
        while (curr != null) {
            // Isolate current node
            Node currsNext = curr.next;
            curr.next = null;

            // Check if data in current node is odd
            // If yes link current node to oddTail and move oddTail
            if (curr.data % 2 != 0) {
                oddTail.next = curr;
                oddTail = oddTail.next;
            } else { // Else link current node to evenTail and move evenTail
                evenTail.next = curr;
                evenTail = evenTail.next;
            }
            curr = currsNext;
        }
        // Join odd and even tail
        evenTail.next = oddDummy.next;
        return evenDummy.next;
    }
}
