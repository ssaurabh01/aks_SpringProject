package org.example.twoPointer;

import java.util.ArrayList;
import java.util.List;

public class UnionOf2SortedArrays {
    public static ArrayList<Integer> findUnion(int[] a, int[] b){
        ArrayList<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while(i < a.length && j < b.length){
            if(a[i] < b[j]){
                addIfNotDuplicate(result,a[i]);
                i++;
            } else if (a[i] > b[j]) {
                addIfNotDuplicate(result, b[j]);
                j++;
            }else{
                addIfNotDuplicate(result, a[i]);
                i++;
                j++;
            }
        }

        //baaki bache hue elements
        while (i < a.length){
            addIfNotDuplicate(result, a[i]);
            i++;
        }
        while (j < b.length){
            addIfNotDuplicate(result, b[j]);
            j++;
        }


        return result;
    }

    private static void addIfNotDuplicate(ArrayList<Integer> result, int value) {
        if(result.isEmpty() || result.get(result.size() - 1) != value){
            result.add(value);
        }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3, 5};
        int[] b = {2, 3, 4, 5, 6};

        List<Integer> unionList =  findUnion(a,b);
        System.out.println(unionList);
    }
}
