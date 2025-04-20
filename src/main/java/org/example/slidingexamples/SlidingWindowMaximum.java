package org.example.slidingexamples;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

public class SlidingWindowMaximum {
    public static ArrayList<Integer> maxOfSubarrays(int[] arr, int k){
        int n = arr.length;
        ArrayList<Integer> result = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();

         for(int i = 0; i < n; i++){
             while(!dq.isEmpty() && dq.peek() <= i - k){
                 dq.pollFirst();
             }

             while(!dq.isEmpty() && arr[dq.peekLast()] < arr[i]){
                 dq.pollLast();
             }
             dq.offerLast(i);

             if(i >= k - 1){
                 result.add(arr[dq.peekFirst()]);
             }

         }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 5, 2, 3, 6};
        int k = 3;
        ArrayList<Integer> result = maxOfSubarrays(arr, k);
        System.out.println(result);
    }
}
