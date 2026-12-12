/**
 * Problem Link : https://leetcode.com/problems/minimum-window-substring/
 * Platform     : LeetCode
 * Difficulty   : Hard
 */

class Solution {
    public String minWindow(String s, String t) {
        int minlen=Integer.MAX_VALUE;
        int left=0;
        int start=0;
        int formed=0;
        
        
        HashMap<Character,Integer>map=new HashMap<>();

        for(int i=0;i<t.length();i++)
           map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)+1);
        
        int required=map.size();

        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);

            if(map.containsKey(ch)){
                 map.put(ch,map.get(ch)-1);
                if(map.get(ch)==0)
                   formed++;
            }

            while(formed==required){

                int len=right-left+1;
                if(len<minlen){
                    minlen=len;
                    start=left;
                }

                char out=s.charAt(left);

                if(map.containsKey(out)){
                    map.put(out,map.getOrDefault(out,0)+1);
                     if(map.get(out)>0)
                       formed--;
                }
                left++;
            }
        }
        return minlen==Integer.MAX_VALUE?"":s.substring(start,start+minlen);
           
    }
}
