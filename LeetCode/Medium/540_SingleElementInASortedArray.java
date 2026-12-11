/**
 * Problem Link : https://leetcode.com/problems/single-element-in-a-sorted-array/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left=0;
        int right=nums.length-1;

        while(left<right){
            int mid=(left+((right-left)>>1));

            if(mid%2 == 1)
              mid--;

            if(nums[mid]==nums[mid+1])
             left=mid+2;
            
            else
             right=mid-1;

        }
        return nums[left];
    }
}
