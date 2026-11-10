package com.real.vivek.linkedlist;

//https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
public class RemoveAllDuplicateFromSortedList {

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
        ListNode ll6 = new ListNode(1, ll5);
        ListNode ll7 = new ListNode(1, ll6);
        // dispaly(ll7);
        dispaly(deleteAllDuplicates(ll7));
    }

    public static ListNode deleteAllDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        // To handle edge case of having duplicates first itself(ex: 1,1.1,2,3), we create a node and attach it to head of our LL so that the first element is different
        ListNode result = new ListNode(-1);
        result.next = head;// attach LL to result
        ListNode curr = result;
        while (curr.next != null && curr.next.next != null) {
            // If we have duplicate perform following action:
            if (curr.next.val == curr.next.next.val) {
                // 1. Place temp pointer at curr.next
                ListNode temp = curr.next;
                // 2. Store duplicate value in variable
                int dupVal = curr.next.val;
                // 3. Move temp to temp.next as long as temp.val == duplicate value
                while (temp != null && temp.val == dupVal) {
                    temp = temp.next;
                }
                // 4. Move curr.next to temp
                curr.next = temp;
            } else {
                curr = curr.next;
            }
        }
        return result.next;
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
