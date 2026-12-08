/**
 * Problem Link : https://leetcode.com/problems/majority-element/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int majorityElement(int[] nums) {
        int count=0;
        int  element=-1;
        for(int i=0;i<nums.length;i++){
            if(count==0){
                element=nums[i];
                count++;
            }
            else if(element==nums[i])
            count++;
            else
            count--;
        }
        count=0;
        for(int i=0;i<nums.length;i++){
            if(element==nums[i])
             count++;
        }
        if(count>nums.length/2)
         return element;
         return 0;
    
}
}
