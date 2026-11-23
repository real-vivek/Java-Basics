package com.real.vivek.linkedlist;

//https://leetcode.com/problems/merge-in-between-linked-lists/
public class MergeInBetweenLL {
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

    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        // Get the prev and next node from where new LL will begin
        ListNode oldListPrev = getNodeAt(list1, a - 1);
        ListNode oldListNext = getNodeAt(list1, b + 1);
        // Get tail of middleList
        ListNode middleListTail = list2;
        while (middleListTail.next != null) {
            middleListTail = middleListTail.next;
        }
        // Insert middleList in middle
        oldListPrev.next = list2;
        middleListTail.next=oldListNext;
        return list1;
    }

    public ListNode getNodeAt(ListNode head, int idx) {
        ListNode curr = head;
        while (idx != 0) {
            curr = curr.next;
            idx--;
        }
        return curr;
    }
}
