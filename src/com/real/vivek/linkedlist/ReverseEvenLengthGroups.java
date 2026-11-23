package com.real.vivek.linkedlist;

//https://leetcode.com/problems/reverse-nodes-in-even-length-groups/description/
public class ReverseEvenLengthGroups {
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

    ListNode tempHead;
    ListNode tempTail;
    ListNode oHead;
    ListNode oTail;

    public ListNode reverseEvenLengthGroups(ListNode head) {
        if (head == null && head.next == null) {
            return head;
        }
        // groupSize which will increment for each iteration
        int groupSize = 1;
        int size = 0;
        ListNode curr = head;
        while (curr != null) {
            curr = curr.next;
            size++;
        }
        curr = head;
        while (size >= groupSize) {
            // When groupSize is even, reverse LL
            if (groupSize % 2 == 0) {
                int tempGrpSize = groupSize;
                while (tempGrpSize > 0) {
                    // Isolate and add first
                    ListNode currsNext = curr.next;
                    curr.next = null;
                    addFirst(curr);
                    curr = currsNext;
                    tempGrpSize--;
                }
                // Link oTail with reversed LL and move oTail
                oTail.next = tempHead;
                oTail = tempTail;
                tempHead = null;
                tempTail = null;
            } else { // If groupSize is odd, just move curr and place oHead,oTail
                if (groupSize == 1) { // Edge case where we initially have LL and groupSize is 1
                    oHead = curr;
                    oTail = curr;
                } else {
                    int tempGrpSize = groupSize - 1;
                    oTail.next = curr; // Linking oTail with curr
                    while (tempGrpSize > 0) { // Then moving curr
                        curr = curr.next;
                        tempGrpSize--;
                    }
                    oTail = curr; // Atlast moving oTail
                }
                curr = curr.next;
            }
            size = size - groupSize;
            groupSize++;
        }
        // After iteration, check for last group size
        int lastGroupSize = 0;
        ListNode tempCurr = curr;
        while (tempCurr != null) {
            tempCurr = tempCurr.next;
            lastGroupSize++;
        }
        // If lastGroupSize is even then reverse LL
        if (lastGroupSize != 0 && lastGroupSize % 2 == 0) {
            int tempGrpSize = lastGroupSize;
            while (tempGrpSize > 0) {
                // Isolate and add first
                ListNode currsNext = curr.next;
                curr.next = null;
                addFirst(curr);
                curr = currsNext;
                tempGrpSize--;
            }
            oTail.next = tempHead;
            oTail = tempTail;
        } else { // If lastGroupSize is odd, just link oTail with curr
            oTail.next = curr;
        }
        return oHead;
    }

    public void addFirst(ListNode node) {
        if (tempHead == null) {
            tempHead = node;
            tempTail = node;
        } else {
            node.next = tempHead;
            tempHead = node;
        }
    }
}
