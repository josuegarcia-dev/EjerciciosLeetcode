package Lote2;

public class RemoveDuplicatesFromSortedList {
	public ListNode deleteDuplicates(ListNode head) {
        ListNode actual=head;
        while(actual.next != null){
            if(actual.val==actual.next.val){
                actual.next = actual.next.next;
                continue;
            } 
            actual=actual.next;
        }   
        return head;
    }
}
