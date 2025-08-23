package org.example.slidingexamples;

import java.util.HashMap;

public class LongestSubarrayWithAtmostTwodDistinctIntegers {
    public static int totalElement(int[] arr){
        int maxLength = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        int left = 0;
        int n= arr.length;
        for(int right = 0; right < n; right++){
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);
            while(map.size() > 2){
                int count = arr[left] - 1;
                if(count == 0){
                    map.remove(arr[left]);
                }else{
                    map.put(arr[left], count);
                }
                left++;
            }
            maxLength = Math.max(maxLength,right - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        int[] arr = {2, 1, 2};
        int result = totalElement(arr);
        System.out.println(result);
    }
}


