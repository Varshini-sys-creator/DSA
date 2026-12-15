/**
 * Problem Link : https://leetcode.com/problems/making-file-names-unique/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public String[] getFolderNames(String[] names) {
        
        HashMap<String,Integer>map=new HashMap<>();
        String[] ans=new String[names.length];

        for(int i=0;i<names.length;i++){
            String name=names[i];
            if(!map.containsKey(name)){
                ans[i]=name;
                map.put(name,1);
            }
            else{
                int k=map.get(name);
                while(map.containsKey(name+"("+k+")")){
                    k++;
                }
                String newname=name+"("+k+")";
                map.put(newname,1);
                map.put(name,k+1);
                ans[i]=newname;
            }
        }
        return ans;
    }
}
