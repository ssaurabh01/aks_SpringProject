package org.example;

import java.util.*;

public class PairSumProblems {

    // 1. Check if a Pair Exists (Sorted Array)
    public static boolean hasPairSorted(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) return true;
            else if (sum < target) left++;
            else right--;
        }
        return false;
    }

    // 2. Return One Pair (Sorted Array)
    public static int[] getOnePairSorted(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) return new int[]{arr[left], arr[right]};
            else if (sum < target) left++;
            else right--;
        }
        return new int[]{-1, -1}; // No pair found
    }

    // 3. Return All Unique Pairs (Sorted Array)
    public static List<int[]> getAllPairsSorted(int[] arr, int target) {
        List<int[]> result = new ArrayList<>();
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                result.add(new int[]{arr[left], arr[right]});
                left++;
                right--;
                // Skip duplicates
                while (left < right && arr[left] == arr[left - 1]) left++;
                while (left < right && arr[right] == arr[right + 1]) right--;
            } else if (sum < target) left++;
            else right--;
        }
        return result;
    }

    // 4. Count Pairs (Sorted Array)
    public static int countPairsSorted(int[] arr, int target) {
        int count = 0;
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                count++;
                left++;
                right--;
            } else if (sum < target) left++;
            else right--;
        }
        return count;
    }

    // 5. Pair Exists (Unsorted Array using HashSet)
    public static boolean hasPairUnsorted(int[] arr, int target) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : arr) {
            if (seen.contains(target - num)) return true;
            seen.add(num);
        }
        return false;
    }

    // 6. Return Indices (Unsorted Array, LeetCode Two Sum)
    public static int[] getPairIndices(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>(); // value -> index
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(arr[i], i);
        }
        return new int[]{-1, -1}; // No pair found
    }

    // 7. Closest Pair to Target (Sorted Array)
    public static int[] closestPairSorted(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int closestSum = Integer.MAX_VALUE;
        int[] pair = new int[2];

        while (left < right) {
            int sum = arr[left] + arr[right];
            if (Math.abs(target - sum) < Math.abs(target - closestSum)) {
                closestSum = sum;
                pair[0] = arr[left];
                pair[1] = arr[right];
            }
            if (sum < target) left++;
            else right--;
        }
        return pair;
    }

    // 8. Multiple Targets (Unsorted Array, Preprocessing with HashSet)
    public static Map<Integer, Boolean> multipleTargetPairs(int[] arr, int[] targets) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : arr) seen.add(num);

        Map<Integer, Boolean> result = new HashMap<>();
        for (int t : targets) {
            boolean found = false;
            for (int num : arr) {
                if (seen.contains(t - num) && (t - num != num || Collections.frequency(Arrays.asList(arr), num) > 1)) {
                    found = true;
                    break;
                }
            }
            result.put(t, found);
        }
        return result;
    }

    // 9. 3-Sum (Find triplets with given sum, Sorted Array)
    public static List<List<Integer>> threeSum(int[] arr, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 2; i++) {
            if (i > 0 && arr[i] == arr[i - 1]) continue; // skip duplicates
            int left = i + 1, right = arr.length - 1;
            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];
                if (sum == target) {
                    result.add(Arrays.asList(arr[i], arr[left], arr[right]));
                    left++; right--;
                    while (left < right && arr[left] == arr[left - 1]) left++;
                    while (left < right && arr[right] == arr[right + 1]) right--;
                } else if (sum < target) left++;
                else right--;
            }
        }
        return result;
    }

    // ----------- Driver Code to Test All ------------
    public static void main(String[] args) {
        int[] sortedArr = {1, 2, 3, 4, 6, 8, 9};
        int[] unsortedArr = {7, 1, 5, 3, 9};
        int target = 10;

        System.out.println("1. Has Pair (Sorted): " + hasPairSorted(sortedArr, target));
        System.out.println("2. One Pair: " + Arrays.toString(getOnePairSorted(sortedArr, target)));
        System.out.println("3. All Pairs: ");
        for (int[] p : getAllPairsSorted(sortedArr, target)) System.out.println(Arrays.toString(p));
        System.out.println("4. Count Pairs: " + countPairsSorted(sortedArr, target));
        System.out.println("5. Has Pair (Unsorted): " + hasPairUnsorted(unsortedArr, target));
        System.out.println("6. Pair Indices: " + Arrays.toString(getPairIndices(unsortedArr, 12)));
        System.out.println("7. Closest Pair: " + Arrays.toString(closestPairSorted(sortedArr, 11)));
        System.out.println("9. Three Sum: " + threeSum(sortedArr, 18));
    }
}

