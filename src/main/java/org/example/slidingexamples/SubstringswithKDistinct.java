package org.example.slidingexamples;

import java.util.ArrayList;
import java.util.HashMap;

public class SubstringswithKDistinct {
    public static int substringDistinct(String s, int k){
        int left = 0, right = 0, count = 0;
        HashMap<Character, Integer> map = new HashMap<>();

            while(right < s.length()){
                char ch = s.charAt(right);
                map.put(ch, map.getOrDefault(ch, 0) + 1);

                //sliding window
                while(map.size() > k){
                    char leftchar = s.charAt(left);
                    map.put(leftchar, map.get(leftchar) - 1);
                    if(map.get(leftchar) == 0){
                        map.remove(leftchar);
                    }
                    left++;
                }
                count += right -left + 1;
                right++;
            }
            return count;
    }

    // Main function to get substrings with exactly K distinct characters
    public static int exactlyKDistinct(String s, int k) {
        if (k == 0) return 0;
        return substringDistinct(s, k) - substringDistinct(s, k - 1);
    }


    public static void main(String[] args) {
        String s = "abc";
        int k = 2;
        int result = exactlyKDistinct(s, k);
        System.out.println(result);
    }
}
