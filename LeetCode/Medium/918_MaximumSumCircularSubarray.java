/**
 * Problem Link : https://leetcode.com/problems/maximum-sum-circular-subarray/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int cursum=0;
        int maxsum=Integer.MIN_VALUE;
        int curmin=0;
        int minsum=Integer.MAX_VALUE;
        int total=0;

        for(int i=0;i<nums.length;i++){
            cursum=Math.max(nums[i],cursum+nums[i]);
            maxsum=Math.max(maxsum,cursum);

            curmin=Math.min(nums[i],curmin+nums[i]);
            minsum=Math.min(minsum,curmin);

            total+=nums[i];

        }
        if(maxsum<0)
           return maxsum;
        
        return Math.max(maxsum,total-minsum);
    }
}
