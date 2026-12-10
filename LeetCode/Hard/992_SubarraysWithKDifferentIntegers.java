/**
 * Problem Link : https://leetcode.com/problems/subarrays-with-k-different-integers/
 * Platform     : LeetCode
 * Difficulty   : Hard
 */

class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atmost(nums,k) - atmost(nums ,k-1);
    }
    
    private int atmost(int[] nums , int k){

        int left =0;
        int count=0;

        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int right =0;right<nums.length;right++){
            mp.put(nums[right],mp.getOrDefault(nums[right],0)+1);

            while(mp.size()>k){
                mp.put(nums[left],mp.get(nums[left])-1);

                if(mp.get(nums[left])==0){
                    mp.remove(nums[left]);
                }
                left++;
            }
           count+= right -left+1;
        }
          return count ;
    }
}
