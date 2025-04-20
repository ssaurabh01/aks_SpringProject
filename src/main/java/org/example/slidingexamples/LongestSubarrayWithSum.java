package org.example.slidingexamples;

import java.util.HashMap;
import java.util.Map;

public class LongestSubarrayWithSum {
    public static int longestSubarray(int arr[] ,int k){
        int n = arr.length;
        int maxLength = 0, currSum = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            currSum += arr[i];

            //full array 0 to n
            if(currSum == k){
                 maxLength = i + 1;
            }

            //check if currSum - k have seen before
            if(map.containsKey(currSum - k)){
                int prevIndex = map.get(currSum - k);
                int length = i - prevIndex;
                maxLength = Math.max(maxLength, length);
            }

            //store first occurrence only
            if(!map.containsKey(currSum)){
                map.put(currSum,i);
            }

        }

        return maxLength;
    }

    public static void main(String[] args) {
        int arr[] = {-5, 8, -14, 2, 4, 12};
        int k  = -5;
        int result = longestSubarray(arr, k);
        System.out.println(result);
    }
}
