/**
 * Problem Link : https://leetcode.com/problems/divide-array-into-equal-pairs/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean divideArray(int[] nums) {

        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mp.put(nums[i], mp.getOrDefault(nums[i], 0) + 1);
        }
        for (int count : mp.values()) {
            if (count % 2 != 0) {
                return false;
            }
        }

        return true;
    }
}

