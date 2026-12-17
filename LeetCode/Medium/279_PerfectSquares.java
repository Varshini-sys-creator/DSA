/**
 * Problem Link : https://leetcode.com/problems/perfect-squares/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {

      public int numSquares(int n) {
         int[] dp=new int[n+1];
         Arrays.fill(dp,-1);
         return nums(n,dp);
    }
    private int nums(int n,int[]dp){
        if(n<=1) 
          return n;
        if(dp[n]==-1){
            int minval=Integer.MAX_VALUE;
            for(int i=1;i*i<=n;i++){
                int v= nums(n-(i*i),dp);
                minval=Math.min(minval,v+1);
            }
            dp[n]=minval;
        }
        
     return dp[n];
}
}
