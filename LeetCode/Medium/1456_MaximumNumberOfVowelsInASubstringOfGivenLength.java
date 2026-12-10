/**
 * Problem Link : https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        int maxcount=0;

        for(int i=0;i<k;i++){
               if(isvowel(s.charAt(i)))
               count++;
        }
        maxcount=count;

        for(int i=k;i<s.length();i++){
            if(isvowel(s.charAt(i)))
             count++;
            if(isvowel(s.charAt(i-k)))
             count--;
            maxcount=Math.max(maxcount,count);
        }

        return maxcount;
    }
    private boolean isvowel(char ch){
        return ch=='a' || ch=='e' || ch=='i' || ch=='o' ||  ch=='u' ;
    }
}
