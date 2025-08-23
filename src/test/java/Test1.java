import java.util.*;

public class Test1 {
//    public static int atMostK(String s, int k){
//        int n = s.length();
//        int count = 0, left = 0;
//        Map<Character, Integer> map = new HashMap<>();
//        for(int  right = 0; right < n ; right++){
//            char c = s.charAt(right);
//            map.put(c,map.getOrDefault(c,0) + 1); //{p :2, q : 2, s: 1}
//            while (map.size() > k){
//                char leftChar = s.charAt(left);
//                map.put(leftChar, map.get(leftChar) - 1);
//                if(map.get(leftChar) == 0){
//                    map.remove(leftChar);
//                }
//                left++;
//            }
//            count += right - left + 1;
//        }
//        return count;
//    }
//    public static int countExactlyK(String s, int k) {
//        return atMostK(s, k) - atMostK(s, k - 1);
//    }

    //----------------------------------------------------------------------
//    public void permuatation(int[] arr){
//        int n = arr.length;
//        int i = n -2;
//        while(i >= 0 && arr[i] >= arr[i + 1]) i--;
//
//        if(i >= 0){
//            int j = n -1;
//            while (arr[j] <= arr[i]) j--;
//
//            swap(arr, i ,j);
//        }
//        reverse(arr, i +1, n -1);
//    }
//
//    private void swap(int[] a, int i, int j) {
//        int temp = a[i];
//        a[i] = a[j];
//        a[j] = temp;
//    }
//
//    private void reverse(int[] a, int x, int y) {
//        while (x < y) swap(a,x++, y++);
//    }
//
//    public static void main(String[] args) {
//        RotateMatrix rm = new RotateMatrix();
//        int[] arr = {1,2,3};
//        rm.permuatation(arr);
//        System.out.println(Arrays.toString(arr));
//    }

    //----------------------------------------------------------

//    public void rotate(int[][] matrix){
//        int n = matrix.length;
//        for(int i = 0; i < n; i++){
//            for(int j = i; j < n; j++){
//                int temp = matrix[i][j];
//                matrix[i][j] = matrix[j][i];
//                matrix[j][i] = temp;
//            }
//        }
//
//        for(int i = 0; i < n; i++){
//            for(int j = 0; j < n/2; j++){
//                int temp = matrix[i][j];
//                matrix[i][j] = matrix[i][n - 1 - j];
//                //why [i][n-1-j]
//                /*Suppose row = {1, 2, 3, 4}, n = 4
//                When j = 0 → swap matrix[i][0] and matrix[i][3] (first and last)
//                When j = 1 → swap matrix[i][1] and matrix[i][2] (second and second-last)
//                So after loop, row = {4, 3, 2, 1} → reversed. */
//                matrix[i][n - 1- j] = temp;
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        RotateMatrix rm = new RotateMatrix();
//
//        int[][] matrix = {
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9}
//        };
//        rm.rotate(matrix);
//
//
//        for(int i = 0; i < matrix.length; i++){
//            System.out.print("{");
//            for(int j = 0; j < matrix[0].length; j++){
//                System.out.print(matrix[i][j]);
//                if(j < matrix[0].length - 1)
//                    System.out.print(",");
//            }
//            System.out.println("}");
//
//        }
//
//    }

    //----------------------------------------------------------------------------------------------
//    public List<String> ranges(int[] arr){
//        int n = arr.length;
//        int start  = arr[0];
//        List<String> result = new ArrayList<>();
//
//        for(int i = 1; i < n; i++){
//            if(arr[i] != arr[i - 1] + 1){
//                if(start == arr[i - 1]){
//                    result.add(String.valueOf(start));
//                }else{
//                    result.add(start + "->" + arr[i- 1]);
//                }
//                start = arr[i];
//            }
//        }
//        if(start == arr[n - 1]){
//            result.add(String.valueOf(start));
//        }else{
//            result.add(start + "->" + arr[n- 1]);
//        }
//        return result;
//    }
//
//    public static void main(String[] args) {
//        RotateMatrix rm = new RotateMatrix();
//        int[] arr = {0,1,2,4,5,7};
//        System.out.println(rm.ranges(arr));
//    }
    public List<int[]> sumPair(int[] arr, int target){
        int n = arr.length;
        int left = 0; int right = n - 1;
        List<int[]> result = new ArrayList<>();

        while(left < right){
            int sum = arr[left] + arr[right];
            if(sum == target){
                result.add(new int[]{left, right});
                left++;
                right--;

                while(left < right && arr[left] == arr[left - 1]) left++;
                while(left < right && arr[right] == arr[right +1]) right--;
            }
            else if(sum < target){
                left++;
            }
            else{
                right--;
            }
        }
        return result;
    }

    public static void main(String[] args) {

    }
}
