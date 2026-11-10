package com.real.vivek.linkedlist;

//https://leetcode.com/problems/reverse-nodes-in-k-group/description/
public class ReverseNodesInKGroup {

    public static ListNode oHead;
    public static ListNode oTail;
    public static ListNode tHead;
    public static ListNode tTail;

    public static void main(String[] args) {
        ListNode ll1 = new ListNode(1);
        ListNode ll2 = new ListNode(2, ll1);
        ListNode ll3 = new ListNode(3, ll2);
        ListNode ll4 = new ListNode(4, ll3);
        ListNode ll5 = new ListNode(5, ll4);
        dispaly(ll5);
        dispaly(reverseKGroup(ll5,3));
    }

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

    public static ListNode reverseKGroup(ListNode head, int k) {
        ListNode curr = head;
        // 1. Get size of LL
        int size = getLinkedListSize(head);
        // 2. Iterate until size is greater than k
        while (size >= k) {
            int tempK = k;
            // 3. Reverse group of size k 
            while (tempK > 0) { 
                // Isolate curr node
                ListNode currsNext = curr.next;
                curr.next = null;

                // addFirst: This action adds curr node as head thus reversing our LL
                addFirstNode(curr);

                // Move curr to next node
                curr = currsNext;
                tempK--;
            }
            // 4. After reversing LL of k size, replace tHead and tTail pointers with oHead and oTail 
            if (oHead == null && oTail == null) { // Initially for first iteration, we assign oHead to tHead and oTail to tTail
                oHead = tHead;
                oTail = tTail;
            } else { // After 1st iteration, we join the the 2 LL by linking oTail to tHead
                oTail.next = tHead;
                oTail = tTail;
            }
            tHead = null;
            tTail = null;
            size = size - k;
        }
        // 5. If size of list is now less than k, we attach rest of list to oTail, doesn't matter even if curr is null
        oTail.next = curr;
        return oHead;
    }

    public static int getLinkedListSize(ListNode head) {
        int elementCount = 0;
        while (head != null) {
            head = head.next;
            elementCount++;
        }
        return elementCount;
    }

    // Similar to addFirst method present in LL construction
    public static void addFirstNode(ListNode curr) {
        if (tHead == null) {
            tHead = curr;
            tTail = curr;
        } else {
            curr.next = tHead;
            tHead = curr;
        }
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
