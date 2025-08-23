package org.example.twoPointer;

import java.util.Arrays;

public class MinimizeTheHeights {
    public static int getMinDiff(int[] arr, int k){
        int n = arr.length;
        Arrays.sort(arr);
        if(n <= 1) return 0;
        int smallest = arr[0] + k;
        int ans = arr[n - 1] - arr[0];

        for(int right = 0; right < n - 1; right++){
            int minDiff = Math.min(smallest, arr[right + 1] - k);
            int maxDiff = Math.max(arr[right] + k,arr[n - 1] - k);
            //if (minDiff < 0) continue; because in Minimize the Heights I negative value we can add.
            ans = Math.min(ans,maxDiff - minDiff);
        }


        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1 ,8, 10, 6, 4, 6, 9, 1};
        int k = 7;
        int result = getMinDiff(arr,k);
        System.out.println(result);
    }
}
