package org.example.twoPointer;

public class PalindromeSentence {
    public boolean isPalinSent(String s){
        if(s == null) return false;

        int left = 0, right = s.length() - 1;
        while(left < right){
            while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
                right--;
            }
            if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "ABC $. def01ASDF";
        PalindromeSentence result = new PalindromeSentence();
        System.out.println(result.isPalinSent(s));
    }
}
