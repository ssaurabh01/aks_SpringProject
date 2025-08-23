package org.example.stack_based;

import java.util.Stack;

public class ValidParenthesesSubstring {
    public static int maxLen(String s){
        int maxLength = 0;
        Stack<Integer> stack = new Stack<>();
        stack.push(-1); //Initialize
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i); // this char
            if(ch == '('){ // if we use here " " it will throw error because it used for string.
                stack.push(i);
            }else{
                stack.pop();

                if(stack.isEmpty()){
                    stack.push(i); // to rebase kyu ki yaha pe ham pop karwa ke equal mai la rahe hai
                }else {
                    int currentLength = i - stack.peek();
                    maxLength = Math.max(maxLength, currentLength);
                }
            }
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "(()())";
        int result = maxLen(s);
        System.out.println(result);
    }
}
