package com.real.vivek.linkedlist;

//https://leetcode.com/problems/palindrome-linked-list/description/
public class PalindromeList {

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
        ListNode ll1 = new ListNode(1);
        ListNode ll2 = new ListNode(2, ll1);
        ListNode ll3 = new ListNode(2, ll2);
        ListNode ll4 = new ListNode(1, ll3);

        System.out.println(isPalindrome(ll4));

    }

    public static boolean isPalindrome(ListNode head) {

        // 1. Find first middle element of LL
        ListNode firstMiddle = findFirstMiddle(head);

        // 2. Break list after first middle element to create new LL
        ListNode secondListHead = firstMiddle.next;
        firstMiddle.next = null;// breaking link with 1st LL
        dispaly(secondListHead);

        // 3. Reversing second LL
        ListNode secondListReversedHead = reverse(secondListHead);

        // 4.Comparing val in each ListNode and returning false if they don't match
        while (head != null && secondListReversedHead != null) { // Here instead we can have pointers temp1 and temp2 which point to head and secondListReversedHead
            if (head.val != secondListReversedHead.val) {
                return false;
            }
            head = head.next;
            secondListReversedHead = secondListReversedHead.next;
        }
        if (head == null && secondListReversedHead == null) {// Check if both pointers have reached null i.e. we have iterated over both LL
            return true;
        } else {
            return false;
        }
    }

    public static ListNode findFirstMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }
        return prev;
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
