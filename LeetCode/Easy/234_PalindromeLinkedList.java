/**
 * Problem Link : https://leetcode.com/problems/palindrome-linked-list/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;

        if(head==null || head.next==null)
          return true;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        if(fast!=null)
         slow=slow.next;

        ListNode second=slow.next;
       
        ListNode pre=null;
        ListNode cur=slow;
        while(cur!=null){
            ListNode next=cur.next;
            cur.next=pre;
            pre=cur;
            cur=next;
        }
        second=pre;

        ListNode first=head;
        while(second!=null){
            if(first.val!=second.val)
              return false;
            first=first.next;
            second=second.next;
        }
    return true;
    }
}
