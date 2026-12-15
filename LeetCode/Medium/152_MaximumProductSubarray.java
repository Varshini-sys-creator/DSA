/**
 * Problem Link : https://leetcode.com/problems/maximum-product-subarray/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int maxProduct(int[] nums) {

        int maxend = nums[0];
        int minend = nums[0];
        int maxpro = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int tempmax = Math.max(nums[i],
                    Math.max(nums[i] * maxend, nums[i] * minend));

            int tempmin = Math.min(nums[i],
                    Math.min(nums[i] * maxend, nums[i] * minend));

            maxend = tempmax;
            minend = tempmin;

            maxpro = Math.max(maxpro, maxend);
        }

        return maxpro;
    }
}
