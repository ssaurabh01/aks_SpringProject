package org.example.twoPointer;

public class ContainerWithMostWater {
    public int maxWater(int[] arr){
        int n = arr.length;
        int water = 0;
        int left = 0, right= n -1;
        while(left < right){
            int height = Math.min(arr[left], arr[right]);
            int width  = right - left;
            int currWater = height * width;
            water = Math.max(water, currWater);
            // move the smaller height pointer
            if (arr[left] < arr[right]) {
                left++;
            } else {
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        ContainerWithMostWater containerWithMostWater = new ContainerWithMostWater();
        int[] arr = {2, 1, 8, 6, 4, 6, 5, 5};
        int result = containerWithMostWater.maxWater(arr);
        System.out.println(result);
    }
}
