package com.real.vivek.linkedlist;

//https://leetcode.com/problems/reverse-linked-list-ii/description/
public class ReversePartOfLL {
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

    public ListNode reverseBetween(ListNode head, int left, int right) {
        // Adding new node and moving head
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        head = dummy;

        // Get originalList previous and newLL tail
        ListNode originalLLPrev = getNodeAt(head, left - 1);
        ListNode newListTail = getNodeAt(head, right);
        // Creating new list and saving ptr where we start originalList again
        ListNode newListHead = originalLLPrev.next;
        originalLLPrev.next = null;
        ListNode originalLLNext = newListTail.next;
        newListTail.next = null;
        // Reversing new List
        ListNode newReversedHead = reverse(newListHead);
        // Linking with originalList with new LL
        originalLLPrev.next = newReversedHead;
        newListHead.next = originalLLNext;
        return dummy.next;

    }

    public ListNode getNodeAt(ListNode head, int idx) {
        ListNode curr = head;
        while (curr != null && idx != 0) {
            curr = curr.next;
            idx--;
        }
        return curr;
    }

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode currsNext = curr.next;
            curr.next = prev;
            prev = curr;
            curr = currsNext;
        }
        return prev;
    }
}
