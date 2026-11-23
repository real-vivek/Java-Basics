package com.real.vivek.linkedlist;

//https://leetcode.com/problems/rotate-list/description/
public class RotateLL {
    static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    // Approach 1: Get last node and do addFirst
    // public ListNode rotateRight(ListNode head, int k) {
    // if (head == null || head.next == null) {
    // return head;
    // }
    // int size = 0;
    // ListNode ptr = head;
    // while (ptr != null) {
    // ptr = ptr.next;
    // size++;
    // }
    // // If size k is greater than size take mod
    // if (k > size) {
    // k = k % size;
    // }

    // while (k > 0) {
    // // Get secondLast node
    // ListNode secondLast = head;
    // while (secondLast.next != null && secondLast.next.next != null) {
    // secondLast = secondLast.next;
    // }
    // // Isolate node at tail and do addFirst
    // ListNode tail = secondLast.next;
    // secondLast.next = null;
    // tail.next = head;
    // head = tail;
    // k--;
    // }
    // return head;
    // }

    // Approach 2: Get node at k-1 position, create new LL from kth position and link new LL to head 
    public ListNode rotateRight(ListNode head, int k) {
        ListNode curr = head;
        int size = 0;
        while (curr != null) {
            curr = curr.next;
            size++;
        }
        if (head == null || head.next == null) {// Handling edge cases
            return head;
        }
        k = k % size;
        // If k is same as size or 0, don't rotate
        if (k == 0) {
            return head;
        }
        ListNode slow = head;
        ListNode fast = head;

        // slow pointer will point to node at k-1 position
        int tempK = k + 1; // To get node at k-1 position from last, we first place slow pointer at head and fast pointer at k+1 position
        while (tempK > 0) {
            fast = fast.next;
            tempK--;
        }
        // Then move fast and slow pointer until fast reaches null
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }

        // Create new LL from kth position
        ListNode slowsNext = slow.next;
        slow.next = null;

        // Get tail of new LL
        ListNode newLLTail = slowsNext;
        while (newLLTail != null && newLLTail.next != null) {
            newLLTail = newLLTail.next;
        }
        // Then link with head of original LL and move head
        newLLTail.next = head;
        head = slowsNext;

        return head;
    }

}
