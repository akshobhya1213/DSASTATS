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


    private ListNode reverselist(ListNode head){
         
         ListNode prev = null;
         ListNode current = head;

        while(current != null){
          ListNode newone = current.next;
          current.next = prev;
          prev = current;
          current = newone;

        }

        head = prev;

        return prev;
    }
    public boolean isPalindrome(ListNode head) {
          ListNode slow = head;
         ListNode fast = head;


     while(fast != null && fast.next!= null){
           slow = slow.next;
           fast = fast.next.next;
      }

      if(fast != null ){
        slow = slow.next;
      }
       

      slow = reverselist(slow);
      fast = head;


      while(slow != null){


        if(fast.val != slow.val){
            return false;
        }

        slow = slow.next;
        fast = fast.next;


        
      } 
      return true;
    }
}