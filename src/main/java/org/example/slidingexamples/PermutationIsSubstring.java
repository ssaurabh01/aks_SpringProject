package org.example.slidingexamples;

import java.util.Arrays;
import java.util.WeakHashMap;

public class PermutationIsSubstring {
    public boolean search(String txt, String pat){
        int a = txt.length();
        int b = pat.length();
        if(a < b || a == 0 || b == 0){
            return false;
        }
        int[] parFreq = new int[26];
        for(char ch: pat.toCharArray()){
            parFreq[ch - 'a']++;
        }

        int[] windowFreq = new int[26];
        for(int i = 0; i < b; i++){
            windowFreq[txt.charAt(i) -'a']++;
        }
        if(Arrays.equals(windowFreq, parFreq)){
            return true;
        }
//sliding window
        for(int i = b; i < a; i++){
            windowFreq[txt.charAt(i - b) - 'a']--;
            windowFreq[txt.charAt(i) - 'a']++;

            if(Arrays.equals(parFreq, windowFreq)){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        PermutationIsSubstring permutationIsSubstring = new PermutationIsSubstring();
        boolean result = permutationIsSubstring.search("geeks", "eke");
        System.out.println(result);
    }
}
