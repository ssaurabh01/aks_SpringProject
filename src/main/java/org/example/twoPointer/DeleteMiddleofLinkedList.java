package org.example.twoPointer;

import java.util.LinkedList;

public class DeleteMiddleofLinkedList {
    public static LinkedList<Integer> midList(LinkedList<Integer> linkedList){
        if(linkedList.size() == 1){
            return null;
        }
        if(linkedList.size() % 2 == 0){
            int midValue = linkedList.size() / 2;
            linkedList.remove(midValue);
            return linkedList;
        }else {
            int midValue = linkedList.size() / 2;
            linkedList.remove(midValue);
            return linkedList;
        }
    }

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        //list.add(6);
        LinkedList<Integer> result = midList(list);
        System.out.println(result);

    }
}
