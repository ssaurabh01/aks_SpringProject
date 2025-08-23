package org.example.twoPointer;

import java.util.ArrayList;
import java.util.Arrays;

public class SumPairClosestToTarget {
    public static ArrayList<Integer> sumClose(int[] arr, int target) {
        Arrays.sort(arr);
        int left = 0, right = arr.length - 1;
        int closetDiff = Integer.MAX_VALUE;
        int maxPairDiff = Integer.MIN_VALUE;
        ArrayList<Integer> newArr = new ArrayList<>();;
        while (left < right) {
            int sum = arr[left] + arr[right];
            int diffToTarget = Math.abs(sum-target);
            int pairDiff = Math.abs(arr[right] - arr[left]);
            if (diffToTarget < closetDiff || (pairDiff > maxPairDiff && diffToTarget == closetDiff)) {
                closetDiff = diffToTarget;
                maxPairDiff = pairDiff;
                newArr.clear();
                newArr.add(arr[left]);
                newArr.add(arr[right]);

            } else if(sum < target){
                left++;
            }else{
                right--;
            }
        }
        return newArr;
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 7, 1, 4};
        int target = 10;
        ArrayList<Integer> result = sumClose(arr, target);
        System.out.println(result);

    }
}
