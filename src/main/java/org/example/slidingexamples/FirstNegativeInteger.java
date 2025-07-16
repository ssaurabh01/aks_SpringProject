package org.example.slidingexamples;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class FirstNegativeInteger {
    public static List<Integer> firstNegInt(int []arr, int k){
        List<Integer> result = new ArrayList<>();
        Deque<Integer>  dq = new LinkedList<>();
        int n = arr.length;

        for(int i = 0; i < n; i++){
            if(arr[i] < 0){
                dq.add(i);
            }
            if(!dq.isEmpty() && dq.peek() <= i -k){
                dq.poll();
            }
            if( i >= k - 1){
                if(!dq.isEmpty()){
                    result.add(arr[dq.peek()]);
                }
                else{
                    result.add(0);
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int []arr = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;
        List<Integer> result = firstNegInt(arr,k);
        System.out.println(result);
    }
}
