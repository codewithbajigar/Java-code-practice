import java.util.List;

class ListNode{
    int val;
    ListNode next;
    ListNode pre;
    ListNode(int val){
        this.val = val;
    }
    
}
class DoublyLinkedList{
    ListNode head;
    ListNode tail;
    int size;
    int size(){
        return  size;
    }
    void insertAtHeaed(int val){
        ListNode temp = new ListNode(val);
        if(head == null) head = tail = temp;
        else{
            temp.next = head;
            head.pre = temp;
            head = temp;
        }
        size++;
    }

    void insertAtTail(int val){
        ListNode temp = new ListNode(val);
        if(head == null) head = tail = temp;
        else{
            tail.next = temp;
            temp.pre = tail;
            tail = temp;
        }
        size++;
    }

    void display(){
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val+" -> ");
            temp = temp.next;
        }
        System.out.println();
    }
    void displayReverse(){
        ListNode temp = tail;
        while (temp != null) {
            System.out.print(temp.val+" -> ");
            temp = temp.pre;
        }
        System.out.println();
    }

    void deleteAtHead(){
        if(size == 0){
            System.out.println("List is Empty.");
        }
        if(size == 1) head = tail = null;
        else{
            head = head.next;
            head.pre = null;
        }
        size--;
    }
    void deleteAtTail(){

        if(size == 0){
            System.out.println("List is Empty.");
        }
        if(size == 1) head = tail = null;
        else{
            tail = tail.pre;
            tail.next = null;
        }
        size--;
    }

    void insert(int index , int val){
        if(index < 0 || index > size) {
            System.out.println("Invalid Index! , " + val + " can not add at "+index +" Index.");
            return ;
        }
        if(index == 0) {
            insertAtHeaed(val);
            return ;
        }
        if(index == size){
            insertAtTail(val);
            return ;
        }
        ListNode newNode = new ListNode(val);
        ListNode temp = head;
        for(int i = 0 ; i < index-1 ; i++){
            temp = temp.next;
        }
        newNode.pre = temp;
        newNode.next = temp.next;
        temp.next = newNode;
        newNode.next.pre = newNode;
        size++;
    }

    void delete(int index){
        if(index < 0 || index >= size) {
            System.out.println("Invalid Index ! "+index +" Index can not be delete.");
            return ;
        }
        if(index == 0) {
            deleteAtHead();
            return ;
        }
        if(index == size-1){
            deleteAtTail();
            return ;
        }
        ListNode temp = head;
        for(int i = 0 ; i < index-1 ; i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;
        temp.next.pre = temp;
        size--;
    }
}
public class DoublyLinkedListClass {
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtHeaed(10);
        list.insertAtHeaed(20);
        list.insertAtHeaed(30);
        list.insertAtHeaed(40);
        list.insertAtTail(50);
        // list.display();
        // list.deleteAtHead();
        // list.display();
        // list.deleteAtTail();
        // list.insert(0, 100);
        // list.insert(2, 500);
        // list.insert(9, 10000);
        // list.insert(5, 50000);
        list.display();
        // list.delete(0);
        // list.delete(5);
        list.delete(5);
        list.delete(0);
        list.delete(3);
        list.display();
        System.out.println("size : "+list.size());
        // list.displayReverse();
    }    
}
