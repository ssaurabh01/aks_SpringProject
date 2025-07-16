package org.example.slidingexamples;

public class MaximumSizeOfSubarray {
    public static int maximumSumSubarray(int[] arr, int k){
        int n = arr.length;
        int maxSum = 0;
        int currSum = 0;
        for(int i = 0; i < k; i++){
            currSum += arr[i];
        }
        maxSum = currSum;

        for(int j = k; j < n; j++){
            currSum += arr[j] - arr[j-k];
            maxSum = Math.max(maxSum, currSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr= {1, 4, 2, 10, 23, 3, 1, 0, 20};
        int k = 4;
        int result = maximumSumSubarray(arr, k);
        System.out.println(result);

    }
}
