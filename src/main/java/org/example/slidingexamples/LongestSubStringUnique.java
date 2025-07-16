package org.example.slidingexamples;

import java.util.HashSet;
import java.util.Set;

public class LongestSubStringUnique {
    public static int uniqueLongestSubString(String S){
        int n = S.length();
        int maxLength = 0;
        int left = 0;
        Set<Character> set = new HashSet<>();

        for(int i = 0; i < n; i++){
            while(set.contains(S.charAt(i))){
                set.remove(S.charAt(left));
                left++;
            }
            set.add(S.charAt(i));
            maxLength = Math.max(maxLength, i - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String S = "abcabcbb";
        int result = uniqueLongestSubString(S);
        System.out.println(result);
    }
}
