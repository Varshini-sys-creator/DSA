/**
 * Problem Link : https://leetcode.com/problems/jump-game-ii/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int jump(int[] nums) {
        int far=0;
        int curend=0;
        int jump=0;

        for(int i=0;i<nums.length-1;i++){
          far=Math.max(far,nums[i]+i);

          if(i==curend){
            jump++;
            curend=far;
          }
        }
        return jump;
    }
}
