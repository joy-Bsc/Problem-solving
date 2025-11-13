class ListNode{
    int val;
    ListNode next;
    ListNode(int x){
        val = x;
    }
}

public class DeleteNthNode {
    public ListNode removeNthNodeFromEnd(ListNode head , int n){
        int length = 0;
        ListNode temp = head;

        while(temp != null){
            length++;
            temp = temp.next;
        }
        if(length == n){
            return head.next;
        }
        temp =head;
        for(int i = 1; i < length - n; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;

    }

    public static void main(String[] args) {
         DeleteNthNode obj = new DeleteNthNode();
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        ListNode result = obj.removeNthNodeFromEnd(head,2);
        while(result != null){
            System.out.print(result.val + " ");
            result = result.next;
        }
        System.out.println();
    }
}
