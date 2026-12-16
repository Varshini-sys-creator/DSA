/**
 * Problem Link : https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int longestSubarray(int[] nums) {
        int curlen=0;
        int maxlen=0;
        int zero=0;
        int left=0;


        for(int right=0;right<nums.length;right++){
            curlen++;

            if(nums[right]==0)
              zero++;
            
            while(zero>1){
                if(nums[left]==0)
                 zero--;
                left++;
                curlen--;
            }
            maxlen=Math.max(maxlen,right-left);
        }
        return maxlen;
    }
}
