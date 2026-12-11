/**
 * Problem Link : https://leetcode.com/problems/product-of-array-except-self/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int[] prepro=new int[nums.length];
        int[] sufpro=new int[nums.length];
        int[] ans= new int[nums.length];
        prepro[0]=1;
        sufpro[nums.length-1]=1;

        for(int i=1;i<nums.length;i++){
               prepro[i]=prepro[i-1]*nums[i-1];
        }
        for(int i=nums.length-2;i>=0;i--){
            sufpro[i]=sufpro[i+1]*nums[i+1];
        }
        for(int i=0;i<nums.length;i++){
            ans[i]=prepro[i]*sufpro[i];
        }
        return ans;
    }
}
