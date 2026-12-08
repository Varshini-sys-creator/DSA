/**
 * Problem Link : https://leetcode.com/problems/trapping-rain-water/
 * Platform     : LeetCode
 * Difficulty   : Hard
 */

class Solution {
    public int trap(int[] height) {
        int res=0;
        int left = 1;
        int right = height.length-2;
        int leftmax=height[0];
        int rightmax=height[height.length-1];

        while(left<=right){
            if(leftmax<rightmax){
                if(leftmax>height[left]){
                    res+=(leftmax-height[left]);
                }
                else{
                    leftmax=height[left];
                }
                left++;
            }
            else{
                if(rightmax>height[right]){
                    res+=(rightmax-height[right]);
                }
                else{
                    rightmax=height[right];
                }
                right--;
            }
        }
     return res;
    }
}
