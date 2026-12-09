/**
 * Problem Link : https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
 * Platform     : LeetCode
 * Difficulty   : Medium
 */

class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int total=0;
        int windowsum=0;
        int minsum=Integer.MAX_VALUE;
        int windowsize=cardPoints.length-k;

        for(int i=0; i<cardPoints.length;i++){
            total+=cardPoints[i];
        }
        if (windowsize==0)
          return total;

        for(int i=0;i<cardPoints.length;i++){
            windowsum+=cardPoints[i];

            if(i>=windowsize)
               windowsum-=cardPoints[i-windowsize];

            if(i>=windowsize-1)
            minsum=Math.min(windowsum,minsum);
        }
        return total-minsum;


        
    }
}
