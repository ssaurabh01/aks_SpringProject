package org.example.twoPointer;

import java.util.Arrays;

public class TripletsWithSmallerSum {
    public static long countTriplets(int n, int sum, long[] arr){
        Arrays.sort(arr);
        long count = 0;
        for(int i = 0; i < n - 2; i++){
            int left = i + 1, right = n - 1;
            while(left < right){
                long currSum = arr[left] + arr[right]+ arr[i];
                if(currSum < sum){
                    count += (right -left);
                    left++;
                }else{
                    right--;
                }
            }


        }
        return count;
    }

    public static void main(String[] args) {
        long[] arr = {5, 1, 3, 4, 7};
        int sum = 12;
        int n = 5;
        long result = countTriplets(n,sum,arr);
        System.out.println(result);

    }
}
