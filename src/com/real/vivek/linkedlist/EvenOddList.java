package com.real.vivek.linkedlist;

//https://leetcode.com/problems/odd-even-linked-list/description/
public class EvenOddList {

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
        ListNode ll2 = new ListNode(20, ll1);
        ListNode ll3 = new ListNode(2, ll2);
        ListNode ll4 = new ListNode(10, ll3);
        ListNode ll5 = new ListNode(1, ll4);
        dispaly(oddEvenList(ll5));
        // To get original list we can call reOrderEvenOddList on oddEvenList like following:
        // dispaly(reOrderEvenOddList(oddEvenList(ll5)));
        // However be careful that we call oddEvenList method only once because this method does permanent changes(in heap) i.e. either call 
        // dispaly(oddEvenList(ll5)); or call dispaly(reOrderEvenOddList(oddEvenList(ll5)));
        // If we do head.next=temp, change is made in heap which changes acutal LL even though change is made on a copy of reference variable
        // However if we do head=head.next, change is made only on local reference variable i.e. it is temporary change in stack
        // Another way is to store oddEvenList in a variable and pass it like following:
        // ListNode oddEvenListNode=oddEvenList(ll5);
        // dispaly(oddEvenListNode);
        // dispaly(reOrderEvenOddList(oddEvenListNode)); // Do remember that here too, the original list(oddEvenListNode) will be affected after call to reOrderEvenOddList
    }

    public static ListNode oddEvenList(ListNode head) {
        // Create 2 dummy lists and 2 pointers to track tail
        ListNode oddDummy = new ListNode(-1);
        ListNode evenDummy = new ListNode(-1);
        ListNode oddDummyTail = oddDummy;
        ListNode evenDummyTail = evenDummy;

        // Pointer to track given LL
        ListNode curr = head;
        
        //Counter to track even or odd index of list which starts with 1
        int counter = 1;
        while (curr != null) {
            // Isolate current node
            ListNode currsNext = curr.next;
            curr.next = null;

            // Check if index is odd or even and add accordingly to odd or even LL
            // Also move odd or even pointers after linking
            if (counter % 2 != 0) {
                oddDummyTail.next = curr;
                oddDummyTail = oddDummyTail.next;
            } else {
                evenDummyTail.next = curr;
                evenDummyTail = curr;
            }
            // Moving current pointer
            curr = currsNext;
            counter++;
        }
        // Join odd and even LL
        oddDummyTail.next = evenDummy.next;
        return oddDummy.next;
    }

    public static void dispaly(ListNode head) {
        ListNode tempNode = head;
        while (tempNode != null) {
            System.out.print(tempNode.val + ", ");
            tempNode = tempNode.next;
        }
        System.out.println();
    }

    public static ListNode reOrderEvenOddList(ListNode head) {
        // 1. Find first middle element of LL
        ListNode firstMiddle = findFirstMiddle(head);

        // 2. Break list after first middle element to create new LL
        ListNode secondListHead = firstMiddle.next;
        firstMiddle.next = null;// breaking link with 1st LL

        // 3. Here we create a dummy pointer which will act as head of our result and a poitner which will move as we add ListNodes
        ListNode dummyListNode = new ListNode(-1);
        ListNode dummyListNodePtr = dummyListNode;

        // 4. We isolate 1 element from both the list and add them to the dummyListNode
        while (head != null && secondListHead != null) { // here we can have temp variables pointing to head and secondListReversedHead and iterate over them
            ListNode headsNextNode = head.next;
            ListNode secondListReversedHeadsNextNode = secondListHead.next;

            // Isolating each ListNode
            head.next = null;
            secondListHead.next = null;

            // Linking with result list amd moving dummyListNodePtr as we add elements
            dummyListNodePtr.next = head;
            dummyListNodePtr = dummyListNodePtr.next;
            dummyListNodePtr.next = secondListHead;
            dummyListNodePtr = dummyListNodePtr.next;

            // Moving head and secondListReversedHead
            head = headsNextNode;
            secondListHead = secondListReversedHeadsNextNode;
        }
        // To handle scenario where size is odd
        if (head != null) {
            dummyListNodePtr.next = head;
        }
        return dummyListNode.next;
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

}
