package com.real.vivek.linkedlist;

//https://leetcode.com/problems/merge-two-sorted-lists/
public class Merge2SortedLL {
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

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode ptr1 = list1;
        ListNode ptr2 = list2;
        ListNode curr = dummy;
        while (ptr1 != null && ptr2 != null) {
            if (ptr1.val < ptr2.val) {
                // Isolate ptr1
                ListNode ptr1sNext = ptr1.next;
                ptr1.next = null; // here instead we can just do curr.next=ptr1; ptr1=ptr1.next as there is only 1 next
                curr.next = ptr1;
                ptr1 = ptr1sNext;
            } else if (ptr1.val > ptr2.val) {
                // Isolate ptr2
                ListNode ptr2sNext = ptr2.next;
                ptr2.next = null;
                curr.next = ptr2;
                ptr2 = ptr2sNext;
            } else {
                // Isolate ptr1 and connect and move curr
                ListNode ptr1sNext = ptr1.next;
                ptr1.next = null;
                curr.next = ptr1;
                ptr1 = ptr1sNext;
                curr = curr.next;
                // Isolate ptr2
                ListNode ptr2sNext = ptr2.next;
                ptr2.next = null;
                curr.next = ptr2;
                ptr2 = ptr2sNext;
            }
            curr = curr.next;
        }
        if (ptr1 != null) {
            curr.next = ptr1;
        }
        if (ptr2 != null) {
            curr.next = ptr2;
        }
        return dummy.next;
    }
}
