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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    //     ListNode Dummy=new ListNode(0);
    //     int rem=0;
        
       
        
    //   ListNode node=Dummy;  
    //   while(l1!=null || l2!=null){
    //     int sum=0;
    //        if(l1!=null){
    //         sum=sum+l1.val;
    //         l1=l1.next;
    //        }
    //        if(l2!=null){
    //         sum=sum+l2.val;
    //         l2=l2.next;
    //        }
    //        sum+=rem;
    //        rem=sum/10;
    //        ListNode curr=new ListNode(sum%10);
    //        node.next=curr;
    //        node=node.next;
    //   }
    //   if(rem>0){
    //     ListNode curr=new ListNode(rem);
    //     node.next=curr;
    //     node=node.next;
    //   }
    //   return Dummy.next;


     ListNode startDummy=new ListNode(0);
     ListNode dummy=startDummy;
     int rem=0;
     while(l1!=null  || l2!=null){
        int sum=0;

        if(l1!=null){
           sum=l1.val;
           l1=l1.next;
        }
        if(l2!=null){
            sum+=l2.val;
            l2=l2.next;
        }

        sum+=rem;
        if(sum>=10){
            rem=sum/10;

        }else rem=0;
        ListNode temp=new ListNode(sum%10);
        dummy.next=temp;
        dummy=dummy.next;
     }
     while(rem>0){
        ListNode temp=new ListNode(rem%10);
        dummy.next=temp;
        dummy=dummy.next;
        rem/=10;
     }
     return startDummy.next;
    }
}