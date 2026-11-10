package com.real.vivek.linkedlist;

// https://leetcode.com/problems/add-two-numbers/
public class AddTwoNumsInLL {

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
        ListNode ll1 = new ListNode(9);
        ListNode ll2 = new ListNode(9, ll1);
        ListNode ll3 = new ListNode(9, ll2);

        ListNode ll4 = new ListNode(9);
        ListNode ll5 = new ListNode(9, ll4);
        // Adding [9,9,9] and [9,9] from left to right
        dispaly(addTwoNumbers(ll3,ll5));
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        int carry = 0;
        ListNode result = new ListNode(-1);
        ListNode resultPtr = result;
        while (temp1 != null || temp2 != null || carry != 0) {
            int val1 = 0;
            int val2 = 0;
            if (temp1 != null) {
                val1 = temp1.val;
            }
            if (temp2 != null) {
                val2 = temp2.val;
            }
            int sum = val1 + val2 + carry;
            if (sum >= 10) {
                carry = 1;
                sum = sum % 10;
            } else {
                carry = 0;
            }
            ListNode newNode = new ListNode(sum);
            resultPtr.next = newNode;
            resultPtr = resultPtr.next;
            if (temp1 != null) {
                temp1 = temp1.next;
            }
            if (temp2 != null) {
                temp2 = temp2.next;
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
