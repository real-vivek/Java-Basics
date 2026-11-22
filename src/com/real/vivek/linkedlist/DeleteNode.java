package com.real.vivek.linkedlist;

//https://leetcode.com/problems/delete-node-in-a-linked-list/description/
public class DeleteNode {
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

    public void deleteNode(ListNode node) {
        int tempVal = node.next.val;
        node.next = node.next.next;
        node.val = tempVal;
    }
}
