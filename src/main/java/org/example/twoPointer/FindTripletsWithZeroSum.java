package org.example.twoPointer;

import java.util.Arrays;

public class FindTripletsWithZeroSum {
    public static boolean findTriplets(int[] arr){
        int n = arr.length;
        Arrays.sort(arr);
        if(arr.length < 3){
            return false;
        }
        for(int i = 0; i < n - 2; i++){
            int left = i + 1, right = n - 1;
            while(left < right){
                int sum = arr[left] + arr[right] + arr[i];
                if(sum == 0){

                    return true;
                } else if (sum < 0) {
                    left++;
                }
                else{
                    right--;
                }

            }
        }


        return false;
    }

    public static void main(String[] args) {
        int[] arr = {-5, 3, 3, -1, 0, 10};
        boolean result = findTriplets(arr);
        System.out.println(result);
    }
}
