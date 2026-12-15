/**
 * Problem Link : https://leetcode.com/problems/count-subarrays-with-median-k/
 * Platform     : LeetCode
 * Difficulty   : Hard
 */

class Solution {
    public int countSubarrays(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int idx=0;
        int balance=0;
        int count=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==k){
            idx=i;
            break;
        }
        }
        for(int i=idx-1;i>=0;i--){
            if(nums[i]>k)
              balance++;
            else 
              balance--;
            
            map.put(balance,map.getOrDefault(balance,0)+1);
        }
        balance=0;
        for(int i=idx;i<nums.length;i++){
            if(nums[i]>k)
             balance++;
            else if(nums[i]<k)
               balance--;
            
            count+=map.getOrDefault(-balance,0);
            count+=map.getOrDefault(1-balance,0);
        }
        return count;
    }
}
