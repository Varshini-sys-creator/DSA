/**
 * Problem Link : https://leetcode.com/problems/search-insert-position/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int searchInsert(int[] nums, int target) {
        int low=0,mid;
        int high=nums.length-1;
        while(low<=high){
            mid=low+(high-low)/2;
            if(target==nums[mid])
            return mid;
            if(target<nums[mid])
            high=mid-1;
            if(target>nums[mid])
            low=mid+1;
        }
    
    return low;
    }
}
