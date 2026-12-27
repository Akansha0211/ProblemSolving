package CSESProblems.PracticeFrom28Nov;

/*
* https://www.geeksforgeeks.org/problems/the-celebrity-problem/1
* */
public class CelebrityProblem {
    public static void main(String[] args){
        int[][] mat = {
                {1, 1, 0},
                {0, 1, 0},
                {0, 1, 1}
        };
       // System.out.println(celebritySoln(mat));   // O(n^2) approach
        System.out.println(celebrity(mat));

    }
    public static int celebrity(int mat[][]) {
        // code here
        int n = mat.length;
        int top = 0;
        int bottom = n-1;

        while(top < bottom){
            if(mat[top][bottom] == 1)top++;
            else bottom--;

        }
        if(top > bottom)return -1; //no element left to check
        top = bottom;
        for(int i = 0; i<n;i++){
            if(i == top)continue;
            if(mat[top][i] != 0 || mat[i][top] != 1) {
                return -1;
            }
        }
        return top;

    }

    /*
    * Time complexity : O(n^2)  + O(n) = O(n^2)  ; not accepted in interviews
    * Space complexity : O(2N)
    * */
    public static int celebritySoln(int mat[][]) {
        // code here
        int n = mat.length;  // n*n matrix

        int[] outdegree = new int[n]; // iknow
        int[] indegree = new int[n]; // know me

        for(int i = 0; i<n; i++){
            for(int j = 0; j<n; j++){
                int val =mat[i][j];
                outdegree[i]+= val;
                indegree[j]+= val;
            }
        }

        for(int i = 0; i<n; i++){
            if(outdegree[i] == 1 && indegree[i] == n)return i;
        }
        return -1;
    }
}
