package org.example.stack_based;

import java.util.Stack;

public class TheCelebrityProblem {
    public int celebrity(int[][] mat){
        int n = mat.length;
        Stack<Integer> stack = new Stack<>();

        // Put all persons in stack
        for (int i = 0; i < n; i++) {
            stack.push(i);
        }

        // Eliminate non-celebrities
        while (stack.size() > 1) {
            int i = stack.pop();
            int j = stack.pop();

            if(mat[i][j] == 0){
                stack.push(i);
            }else{
                stack.push(j);
            }

        }

        // Possible celebrity
        int cand = stack.peek();

        //Verify candidate
        for (int i = 0; i < n; i++) {
            if (i != cand) {
                if (mat[i][cand] == 0 || mat[cand][i] == 1) {
                    return -1;
                }
            }
        }

        return cand;
    }

    public static void main(String[] args) {
        TheCelebrityProblem result = new TheCelebrityProblem();

        int[][] mat = {
                {1, 1, 0},
                {0, 1, 0},
                {0, 1, 1}
        };

        System.out.println(result.celebrity(mat));
    }
}
