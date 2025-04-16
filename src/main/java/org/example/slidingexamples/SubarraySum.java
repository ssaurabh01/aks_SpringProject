package org.example.slidingexamples;

import java.util.ArrayList;

public class SubarraySum {
    public static ArrayList<Integer> ArrayWithSum(int[] arr, int k){
        int n  = arr.length;
        int start = 0;
        int currSum = 0;
        ArrayList<Integer> result = new ArrayList<>();

        for(int i = 0; i < n; i++){
            currSum += arr[i];

            while(currSum > k && start <= i ){
                currSum -= arr[start];
                start++;
            }
            if(currSum == k){
                result.add(start + 1);
                result.add(i + 1);

                return result;
            }
        }

        result.add(-1);
        return result ;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 7, 5};
        int k = 12;
        ArrayList<Integer> result =  ArrayWithSum(arr,k);
        System.out.println(result);
    }
}
