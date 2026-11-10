package com.real.vivek.linkedlist;

//https://leetcode.com/problems/copy-list-with-random-pointer/
public class CopyRandomPointerList {

    public static void main(String[] args) {
        RandomListNode ll1 = new RandomListNode(1, null);
        RandomListNode ll2 = new RandomListNode(10, ll1);
        RandomListNode ll3 = new RandomListNode(11, ll2);
        RandomListNode ll4 = new RandomListNode(13, ll3);
        RandomListNode ll5 = new RandomListNode(7, ll4);
        ll1.random = ll3;
        ll2.random = ll1;
        ll3.random = ll5;
        ll4.random = ll2;
        ll5.random = null;
        System.out.println("Original List: ");
        dispaly(ll5);
        System.out.println("Result List With Random: ");
        dispaly(copyRandomListNode(ll5));
    }

    static class RandomListNode {
        int val;
        RandomListNode next;
        RandomListNode random;

        RandomListNode() {
        }

        RandomListNode(int val) {
            this.val = val;
        }

        RandomListNode(int val, RandomListNode next) {
            this.val = val;
            this.next = next;
        }

        RandomListNode(int val, RandomListNode next, RandomListNode random) {
            this.val = val;
            this.next = null;
            this.random = random;
        }
    }

    public static RandomListNode copyRandomListNode(RandomListNode head) {
        // 1. Create copyNodes and link them in b/w
        head = addCopyNodes(head);
        // 2. Assign Random value
        assignRandom(head); // here we pass only head and as we
        // 3. Remove copyList, restore original list and return copyList
        return removeCopyList(head);
    }

    public static RandomListNode removeCopyList(RandomListNode head) {
        RandomListNode result = new RandomListNode(-1);
        RandomListNode resultPtr = result;
        RandomListNode curr = head;
        while (curr != null && curr.next != null) {
            RandomListNode copyNode = curr.next;
            RandomListNode currsNext = curr.next.next;
            // Isolate
            curr.next = null;
            copyNode.next = null;
            // Link with resultPtr and move resultPtr
            resultPtr.next = copyNode;
            resultPtr = resultPtr.next;
            // Restore original list
            curr.next = currsNext;
            // Move curr pointer
            curr = currsNext;
        }
        return result.next;
    }

    // Here we create a copyNode(by copying value) and link the copyNode in between 2 nodes
    public static RandomListNode addCopyNodes(RandomListNode head) {
        RandomListNode curr = head;
        while (curr != null) {
            RandomListNode currsNext = curr.next;
            // Isolate node
            curr.next = null; // Optional as further we are doing curr.next=copyNode
            // Create new node
            RandomListNode copyNode = new RandomListNode(curr.val);
            // Inserting copyNode in b/w
            curr.next = copyNode;
            copyNode.next = currsNext;
            // Move curr pointer
            curr = currsNext;
        }
        return head;
    }

    // Here we set random value for copyNode
    public static void assignRandom(RandomListNode head) {
        while (head != null && head.next != null) {
            if (head.random != null) {
                // We have created copyNode so that we can assign random value which is a tedious task
                head.next.random = head.random.next; // random.next of original node will be the random of copynode(copyNode is present at head.next)
            }
            head = head.next.next; // here we go to next.next as we want to iterate over original list
        }
    }

    public static void dispaly(RandomListNode head) {
        RandomListNode tempNode = head;
        while (tempNode != null) {
            System.out.print("Val: " + tempNode.val + ", ");
            if (tempNode.next != null) {
                System.out.print("Next: " + tempNode.next + ", ");
            }
            if (tempNode.random != null) {
                System.out.print("Random: " + tempNode.random + ", ");
            }
            tempNode = tempNode.next;
            System.out.print("==>");
        }
        System.out.println();
    }
}
