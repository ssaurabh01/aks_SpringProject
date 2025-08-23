package org.example.twoPointer;

public class RemoveAndReverse {
    public String removeReverse(String S){
        int n = S.length();
        int[] freq = new int[26];

        for(char c: S.toCharArray()){
            freq[c - 'a']++;
        }

        StringBuilder sb = new StringBuilder(S);
        int left = 0; int right = n - 1;
        boolean reverseFalg = false;

        while(left <= right) {
            if(!reverseFalg){
                char c = sb.charAt(left);
                if(freq[c - 'a'] >1){
                    freq[c - 'a']--;
                    sb.deleteCharAt(left);
                    reverseFalg = true;
                    right--;
                }else {
                    left++;
                }
            }else{
                char c = sb.charAt(right);
                if(freq[c - 'a'] > 1){
                    freq[c - 'a']--;
                    sb.deleteCharAt(right);
                    right--;
                }else{
                    right--;
                }
            }
        }
        if(reverseFalg ){
            sb.reverse();
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        RemoveAndReverse result = new RemoveAndReverse();

        System.out.println(result.removeReverse("abab"));
    }
}
