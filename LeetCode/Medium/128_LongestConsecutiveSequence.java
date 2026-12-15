/**
 * Problem Link : https://leetcode.com/problems/longest-consecutive-sequence/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        int len=0;

        for(int num:nums){
            set.add(num);
        }

        for(int num:set){
            if(!set.contains(num-1)){
                int cur=num;
                int count=1;
            
            while(set.contains(cur+1)){
                cur++;
                count++;
            }
             len=Math.max(len,count);
            }
              
        }
        return  len;
    }
}
