/**
 * Problem Link : https://leetcode.com/problems/permutation-in-string/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int n=s1.length();
        int m=s2.length();

        HashMap<Character,Integer>s1map=new HashMap<>();
        HashMap<Character,Integer>s2map=new HashMap<>();

        if(n>m)
         return false;

        for(int i=0;i<n;i++)
          s1map.put(s1.charAt(i),s1map.getOrDefault(s1.charAt(i),0)+1);
        for(int i=0;i<n;i++)
          s2map.put(s2.charAt(i),s2map.getOrDefault(s2.charAt(i),0)+1);

        if(s1map.equals(s2map))
         return true;

        for(int i=n;i<m;i++){
            s2map.put(s2.charAt(i),s2map.getOrDefault(s2.charAt(i),0)+1);
            s2map.put(s2.charAt(i-n),s2map.get(s2.charAt(i-n))-1);
            if(s2map.get(s2.charAt(i-n))==0)
              s2map.remove(s2.charAt(i-n));
            if(s1map.equals(s2map))
              return true;
            
        }
          
      return false;

    }
}
