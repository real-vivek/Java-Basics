package com.real.vivek.linkedlist;

//https://leetcode.com/problems/remove-duplicates-from-sorted-list/
public class RemoveDuplicateFromSortedList {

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

    public static void main(String[] args) {
        ListNode ll1 = new ListNode(3);
        ListNode ll2 = new ListNode(3, ll1);
        ListNode ll3 = new ListNode(3, ll2);
        ListNode ll4 = new ListNode(2, ll3);
        ListNode ll5 = new ListNode(1, ll4);
        dispaly(ll5);
        dispaly(deleteDuplicates(ll5));
    }

    public static ListNode deleteDuplicates(ListNode head) {
        ListNode curr = head;
        // We val in curr matches val in curr.next, move curr.next to curr.next.next, thus omitting/removing/deleting curr.next
        while (curr != null && curr.next != null) {
            if (curr.val == curr.next.val) {
                curr.next = curr.next.next;
            } else { // else if curr.val!=curr.next.val, move curr to curr.next
                curr = curr.next;
            }
        }
        return head;
    }

    public static void dispaly(ListNode head) {
        ListNode tempNode = head;
        while (tempNode != null) {
            System.out.print(tempNode.val + ", ");
            tempNode = tempNode.next;
        }
        System.out.println();
    }
}
