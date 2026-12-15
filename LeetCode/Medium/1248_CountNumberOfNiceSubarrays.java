/**
 * Problem Link : https://leetcode.com/problems/count-number-of-nice-subarrays/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int prefix=0;
        int count=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]%2==1)
             prefix++;
            int target=prefix-k;
            if(map.containsKey(target))
              count+=map.get(target);
            map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
        return count;
    }
}
