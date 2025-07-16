package org.example.twoPointer;

public class DetectLoopinLinkedList {
    static class Node{
        int data;
        Node next;
        Node(int d) {
            data = d;
            next = null;
        }
    }
    public static boolean detectLoop(Node head){
        if(head == null && head.next == null) return false;

        Node slow = head, fast = head;
        boolean hasLoop = false;
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;


            if(slow == fast){
                hasLoop = true;
                break;
            }
        }
        return hasLoop;
    }

    //helper method to create a loop in this list
    public static void createLoop(Node head, int pos){
        if(pos == 0) return;
        Node loopNode = null;
        Node current = head;
        int count = 1;

        while (current.next != null){
            if(count == pos){
                loopNode = current;
            }
            current = current.next;
            count++;
        }
        //last node to the loopnode
        current.next = loopNode;
    }

    public static void main(String[] args) {
            int[] values = {1, 2, 3, 4, 5};
            int pos = 0; // Loop from node 5 -> node 3

            Node head = new Node(values[0]);
            Node current = head;

            for(int i = 1; i < values.length; i++){
                current.next = new Node(values[i]);
                current = current.next;
            }

            createLoop(head,pos);

            boolean result = detectLoop(head);
            System.out.println(result);

    }
}
