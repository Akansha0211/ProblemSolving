package CSESProblems.PracticeFrom28Nov;

import java.util.Arrays;

/*
* https://www.geeksforgeeks.org/problems/0-1-knapsack-problem0945/1
* why not greedy
* wt = [51, 50 , 50]
* val = [100, 99, 98]
* W = 100
*
* by greedy i get local optimal answer
* but that's not the global optimal
*
* to get that you need to find all answers and then look for optimal ==> all choices (Dynamic Programming)
* */
public class Knapsack01 {
    public static void main(String[] args){
        int W = 100;
        int[] val = {100, 99, 98};
        int[] wt = {51, 50, 50};

        System.out.println(knapsack(W, val, wt));
    }

    public static int knapsack(int W, int val[], int wt[]) {
        // code here
        int n = val.length;
        int[][] dp = new int[n+1][W+1];
        for(int i =0; i<=n; i++){
            Arrays.fill(dp[i], -1);
        }
        return fractionalKnapsack(W, val, wt, n, dp);
    }
    public static int fractionalKnapsack(int cap, int[] val, int[] wt, int i, int[][]dp){
        if(i == 0)return 0; // reached end of array
        if(cap ==0) return 0;
        if(dp[i][cap] !=-1)return dp[i][cap];
        int take = 0;
        if(wt[i-1] <= cap){
            // 1-based indexing
            take = val[i-1] + fractionalKnapsack(cap-wt[i-1], val, wt, i-1, dp);
        }
        int donTake = fractionalKnapsack(cap, val, wt, i-1, dp);
        return dp[i][cap] =  Math.max(take , donTake);
    }
}
