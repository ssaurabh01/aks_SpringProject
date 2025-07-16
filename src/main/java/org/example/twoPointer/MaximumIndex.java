package org.example.twoPointer;

public class MaximumIndex {
    public static int maxIndexDiff(int[] arr){
        int n = arr.length;
        int[] LMin = new int[n]; // Left side ka min values
        int[] RMax = new int[n]; // Right side ka max values

        //min from left till i
        LMin[0] = arr[0];
        for(int i = 1; i < n; i++){
            LMin[i] = Math.min(arr[i], LMin[i-1]);
            //arr   = [3, 5, 4, 2]
            //LMin  = [3, 3, 3, 2]
        }
        //max from right till j
        RMax[n - 1] = arr[n - 1];
        for(int j = n - 2; j >= 0;j--){
            RMax[j] = Math.max(arr[j], RMax[n - 1]);
            //arr   = [3, 5, 4, 2]
            //RMax  = [5, 5, 4, 2]

        }


        int i = 0, j = 0 , maxDiff = -1;
        while(i < n && j < n){
            if(LMin[i] <= RMax[j]){
                maxDiff = Math.max(maxDiff, j - i);
                j++;
            }else{
                i++;
            }
        }


        return maxDiff;
    }

    public static void main(String[] args) {
        int[] arr =  {28,19, 21, 14, 24, 22, 16, 15, 22, 16, 22, 19, 27, 8, 27};
        int total = maxIndexDiff(arr);
        System.out.println(total);
    }
}
