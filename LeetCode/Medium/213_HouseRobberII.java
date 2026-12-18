/**
 * Problem Link : https://leetcode.com/problems/house-robber-ii/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)
            return nums[0];
        
        int case1=solve(nums,0,n-2);
        int case2=solve(nums,1,n-1);

        return Math.max(case1,case2);
        
    }
    private int solve(int[] nums,int l,int r ){
        int pre1=0;
        int pre2=0;

        for(int i=l;i<=r;i++){
            int cur=Math.max(pre1,nums[i]+pre2);
            pre2=pre1;
            pre1=cur;
        }
        return pre1;
    }
}
