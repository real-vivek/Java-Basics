package com.real.vivek.linkedlist.cyclic;


//https://leetcode.com/problems/linked-list-cycle/
public class IntersectionPoint {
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
        ListNode node1 = new ListNode(5);
        ListNode node2 = new ListNode(4, node1);
        ListNode node3 = new ListNode(8, node2);
        ListNode node4 = new ListNode(1, node3);
        ListNode node5 = new ListNode(4, node4);
        ListNode ll1=node5;

        ListNode node7 = new ListNode(1,node3);
        ListNode node8 = new ListNode(6, node7);
        ListNode node9 = new ListNode(5, node8);

        ListNode ll2=node9;
        
        System.out.println(getIntersectionNode(ll1,ll2).val);

    }

    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode tail = headA;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = headB;//making cyclic LL
        ListNode result = detectCycle(headA);
        tail.next = null; //fixing list
        return result;
    }

    public static ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                slow = head;
                while (fast != slow) {
                    slow = slow.next;
                    fast = fast.next;
                }
                return fast;
            }
        }
        return null;
    }
}
