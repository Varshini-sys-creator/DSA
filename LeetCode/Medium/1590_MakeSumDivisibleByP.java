/**
 * Problem Link : https://leetcode.com/problems/make-sum-divisible-by-p/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int minSubarray(int[] nums, int p) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int n=nums.length;
        long total = 0;
        long prefix = 0;
        int minLen = n;
        
        for(int num:nums) 
            total += num;
        
        int need = (int)(total%p);
        if (need == 0) 
            return 0;
        
        for (int i=0;i<n;i++) {
            prefix = (prefix+nums[i])%p;
            int target = (int)((prefix-need+p)%p);

            if (map.containsKey(target)) {
               int previousIndex = map.get(target);
               int len = i-previousIndex;
               minLen = Math.min(minLen,len);
            }
            map.put((int)prefix,i);
        }

    
        return minLen==n ? -1:minLen;
    }
}

