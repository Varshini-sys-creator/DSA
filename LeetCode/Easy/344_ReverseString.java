/**
 * Problem Link : https://leetcode.com/problems/reverse-string/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public void reverseString(char[] s) {
        rev(s,0,s.length-1);
    }
    private void rev(char[] s,int start,int end){
        if(start>end)
         return;
        char temp=s[start];
        s[start]=s[end];
        s[end]=temp;
        rev(s,start+1,end-1);

        }
    
}
