package org.example.LinkedList;

import java.util.Iterator;
import java.util.LinkedList;

public class Question1 {

    public static int displayIndex(LinkedList<Integer> list, int x){
        //return list.indexOf(x); // we don't need to use indexOf function.
//        for(int i = 0; i < list.size(); i++){ //TC-> O(n^2)
//            if(list.get(i) == x){
//                return i;
//            }
//        }return -1;

        //Using iterator
        Iterator<Integer> it = list.iterator();
        int index = 0;
        while(it.hasNext()){
            if(it.next() == x){
                return index;
            }
            index++;
        }
        return -1;
    }
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(1);
        list.add(5);
        list.add(7);
        list.add(3);
        list.add(8);
        list.add(2);
        list.add(3);
        list.add(9);

        System.out.println(list);

        int index = displayIndex(list, 7);
        if(index != -1){
            System.out.println(index);
        }else{
            System.out.println("Not found");
        }
    }
}
