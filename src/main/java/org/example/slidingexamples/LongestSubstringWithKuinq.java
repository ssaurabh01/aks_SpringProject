package org.example.slidingexamples;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithKuinq {
    public static int longestSubstring(String s, int K){
        int n = s.length();
        int left = 0;
        int maxLength = 0;
        Map<Character, Integer> freqMap = new HashMap<>();

        for(int right = 0; right < n; right++){
            char ch = s.charAt(right);
            freqMap.put(ch,freqMap.getOrDefault(ch, 0)+ 1);

            //shrinking the window until unique char < K
            while (freqMap.size() > K){
                char leftChar = s.charAt(left);
                freqMap.put(leftChar, freqMap.get(leftChar) - 1);
                if(freqMap.get(leftChar) == 0){
                    freqMap.remove(leftChar);
                }
                left++;
            }
            if(freqMap.size() == K){
                maxLength = Math.max(maxLength, right-left + 1);
            }

        }

        return maxLength == 0 ? -1 : maxLength;
    }

    public static void main(String[] args) {
        String s = "aabacbebebe";
        int K = 3;
        int result = longestSubstring(s,K);
        System.out.println( result);
    }
}
