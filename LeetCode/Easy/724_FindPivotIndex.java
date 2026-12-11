/**
 * Problem Link : https://leetcode.com/problems/find-pivot-index/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int pivotIndex(int[] nums) {
        
        int leftsum=0;
        int rightsum=0;
        int total=0;

        for(int i =0;i<nums.length;i++){
            total+=nums[i];
        }
        for(int i=0;i<nums.length;i++){
            rightsum=total-leftsum-nums[i];
            if(leftsum==rightsum)
              return i;
            leftsum+=nums[i];


        }
        return -1;
    }
}
