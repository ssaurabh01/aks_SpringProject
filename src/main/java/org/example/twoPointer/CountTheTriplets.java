package org.example.twoPointer;

import java.util.Arrays;

public class CountTheTriplets {
    public static int countTriplets(int[] arr){
        Arrays.sort(arr);
        int n = arr.length;
        int count = 0 ;
        for(int k = n - 1; k >= 2 ; k--) {
            int i = 0;
            int j = k - 1;

            while (i < j) {
                int sum = arr[i] + arr[j];
                if (sum == arr[k]) {
                    count++;
                    i++;
                    j--;
                } else if (sum < arr[k]) {
                    i++;
                }else {
                    j--;
                }

            }
        }
        return count;
    }
    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 2};
        System.out.println(countTriplets(arr)); // Output: 2 → (1+2=3 and 2+3=5)
    }
}
