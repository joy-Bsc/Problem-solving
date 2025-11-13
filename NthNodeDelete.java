class ListNode1{
    int val;
    ListNode1 next;
    ListNode1(int x){
        val = x;
    }
}
public class NthNodeDelete {
    public ListNode1 removeNthFromEnd(ListNode1 head , int n){
        int length = 0;
        ListNode1 temp = head;
        while(temp != null){
            length++;
            temp = temp.next;
        }
        if(length == n){
            return head.next;
        }
        temp = head;
        for(int i = 1 ; i < length - n ; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }
}
