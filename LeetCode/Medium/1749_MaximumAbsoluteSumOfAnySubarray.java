/**
 * Problem Link : https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxsum=0;
        int maxend=0;
        int minsum=0;
        int minend=0;

        for(int i=0;i<nums.length;i++){
            maxend=Math.max(nums[i],maxend+nums[i]);
            maxsum=Math.max(maxsum,maxend);
            minend=Math.min(nums[i],minend+nums[i]);
            minsum=Math.min(minsum,minend);
            
        }
        return Math.max(maxsum,Math.abs(minsum));
    }
}
