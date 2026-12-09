/**
 * Problem Link : https://leetcode.com/problems/find-all-anagrams-in-a-string/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> ans=new ArrayList<>();
        HashMap<Character,Integer>smap=new HashMap<>();
        HashMap<Character,Integer>pmap=new HashMap<>();


        int n=s.length();
        int m=p.length();
        
        if(m>n)
         return ans;

        for(int i=0;i<m;i++){
            smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<m;i++){
            pmap.put(p.charAt(i),pmap.getOrDefault(p.charAt(i),0)+1);
        }
        if(smap.equals(pmap))
         ans.add(0);

        for(int i=m;i<s.length();i++){
            smap.put(s.charAt(i),smap.getOrDefault(s.charAt(i),0)+1);
            smap.put(s.charAt(i-m),smap.get(s.charAt(i-m))-1);

            if(smap.get(s.charAt(i-m))==0)
              smap.remove(s.charAt(i-m));
            
            if(smap.equals(pmap))
              ans.add(i-m+1);

        }
        return ans;
    }
}
