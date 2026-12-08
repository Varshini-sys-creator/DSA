/**
 * Problem Link : https://leetcode.com/problems/container-with-most-water/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int maxArea(int[] height) {
        int left =0;
        int right = height.length-1;
        int maxarea=0;
        while(left<right){
            int heigh=0;
            int width=0;
            int area=1;
            heigh=Math.min(height[left],height[right]);
            width=right-left;
            area=width*heigh;
            maxarea=Math.max(maxarea,area);
            if(height[left]<height[right])
             left++;
            else
               right--;
        }
        return maxarea;
    }
}
