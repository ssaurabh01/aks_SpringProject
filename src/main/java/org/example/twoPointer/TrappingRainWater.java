package org.example.twoPointer;


public class TrappingRainWater {
    public static int maxWater(int[] arr){
        int n = arr.length;
        int left = 0, right = n - 1;
        int leftMax = 0, rightMax = 0;
        int totalWater = 0;

        while(left < right){
            if(arr[left] < arr[right]){
                if(arr[left] >= leftMax){
                    leftMax = arr[left];
                }else{
                    totalWater += leftMax - arr[left];
                }
                left++;
            }else {
                if(arr[right] >= rightMax){
                    rightMax = arr[right];
                }else {
                    totalWater += rightMax - arr[right];
                }
                right--;
            }

        }
        return totalWater;
    }

    public static void main(String[] args) {
        int[] arr = {3, 0, 1, 0, 4, 0, 2};
        int result = maxWater(arr);
        System.out.println(result);
    }
}
