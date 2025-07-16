package org.example.twoPointer;

import java.util.ArrayList;

public class RemoveDuplicatesSortedArray {
    public static int removeDuplicates(int[] arr){

        //this approach is taking a extra memory, good for beginner
        ArrayList<Integer> result = new ArrayList<>();
        int n = arr.length;

        if (n == 0) return 0;

        result.add(arr[0]);

        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[i - 1]) {
                result.add(arr[i]);
            }
        }

        return result.size();

        /*
        if (arr.length == 0) return 0;
        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            if (arr[j] != arr[i]) {
            i++;
            arr[i] = arr[j];
            }
        }
        return i + 1;
         */
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 2, 2, 2};
        int good = removeDuplicates(arr);
        System.out.println(good); // Output: 1
    }
}
