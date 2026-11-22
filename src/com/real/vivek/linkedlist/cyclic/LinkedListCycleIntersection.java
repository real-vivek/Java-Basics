package com.real.vivek.linkedlist.cyclic;


//https://leetcode.com/problems/linked-list-cycle-ii/
public class LinkedListCycleIntersection {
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
        ListNode ll1 = new ListNode(10);
        ListNode ll2 = new ListNode(20, ll1);
        ll1.next=ll2;
        System.out.println(detectCycle(ll1).val);
    }

    public static ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        // Incase of cyclic LL, this will never be false as cyclic LL doesn't have null node
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                slow = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }
}
