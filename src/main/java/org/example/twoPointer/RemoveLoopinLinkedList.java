package org.example.twoPointer;


public class RemoveLoopinLinkedList {
    static class Node{
        int data;
        Node next;
        Node(int d) {
            data = d;
            next = null;
        }
    }
    public static void removeLoop(Node head){
        Node slow = head;
        Node fast = head;

        //Detect loop
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                break;
            }
        }

        //No loop detect
        if(slow != fast) return;

        //loop remove
        slow = head;
        if(slow == fast){
            while (fast.next != slow){
                fast = fast.next;
            }
            fast.next = null;
            return;
        }
        // General case
        while (slow.next != fast.next) {
            slow = slow.next;
            fast = fast.next;
        }
        fast.next = null;  // Remove loop

    }
    // Check if there is a loop to return true or false
    public static boolean hasLoop(Node head){
        Node slow = head, fast = head;
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast) return true;
        }
        return false;
    }
    // Verify the list remains the same after loop removal
    public static boolean verifyList(Node head, int[] originalValues){
        Node current = head;
        int i = 0;
        while(current != null && i < originalValues.length){
            if(current.data != originalValues[i]) return false;
            current = current.next;
            i++;
        }
        return current == null && i == originalValues.length;
    }
    // Main logic: builds list, adds loop, removes it, verifies
    public static boolean process(int[] values, int pos) {
        if(values.length == 0) return true;

        //build the list
        Node head = new Node(values[0]);
        Node current = head;
        Node loopNode = null;

        for (int i = 1; i < values.length; i++) {
            current.next = new Node(values[i]);
            current = current.next;
            if (i == pos - 1) loopNode = current;
        }

        // Step 2: Create loop if pos > 0
        if (pos > 0) {
            current.next = loopNode;
        }

        // Step 3: Remove the loop
        removeLoop(head);

        // Step 4: Check if loop is removed
        boolean noLoop = !hasLoop(head);

        // Step 5: Verify list data is unchanged
        boolean validStructure = verifyList(head, values);

        return noLoop && validStructure;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5};
        int pos = 3; // Loop from node 5 -> node 3

        boolean result = process(values, pos);
        System.out.println(result);
    }


}
