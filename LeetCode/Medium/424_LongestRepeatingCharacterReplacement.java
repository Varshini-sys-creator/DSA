/**
 * Problem Link : https://leetcode.com/problems/longest-repeating-character-replacement/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character,Integer> map=new HashMap<>();
        int left=0;
        int maxfre=0;
        int maxlen=0;

        for(int right=0;right<s.length();right++){
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            maxfre=Math.max(maxfre,map.get(s.charAt(right)));

           
            while((right-left+1)-maxfre > k){
                map.put(s.charAt(left),map.get(s.charAt(left))-1);

                if(map.get(s.charAt(left))==0)
                 map.remove(s.charAt(left));

                left++;
            }
            maxlen=Math.max(maxlen,right-left+1);
        }
    return maxlen;

    }
}
