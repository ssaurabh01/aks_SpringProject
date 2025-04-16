package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

//https://www.geeksforgeeks.org/window-sliding-technique/?ref=header_ind


public class SlidingWindow {
    public static int maxSubArray(int[] arr, int k){
        int n = arr.length;
        int maxSum = 0, windowSum = 0;

        //first window
        for(int i = 0; i< k; i++){
           windowSum += arr[i];
        }
        maxSum = windowSum;

        //slide window
        for(int end = k; end < n; end++){
            windowSum += arr[end] - arr[end -k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        //SlidingWindow slidingWindow = new SlidingWindow();
        int[] arr ={2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSubArray(arr,k));

        }

}