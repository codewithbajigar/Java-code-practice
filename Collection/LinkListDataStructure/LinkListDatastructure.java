package LinkListDataStructure;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
class LinkListData{
    Node head;
    Node tail;
    int size = 0;
    int capacity;
    LinkListData(int capacity){
        this.capacity = capacity;
    }

    LinkListData(){
        capacity = 10;
    }

    int size(){
        return  size;
    }

    int capacity(){
        return capacity;
    }

    void addFirst(int val){
        Node temp = new Node(val);
        if(head == null) {
            head = tail  = temp;
        }
        else {
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void addAtIndex(int index,int val){
        Node temp = head;
        if(index > size || index < 0 ) {
            System.out.println("Invalid Index.");
        }
        if (index == 0) addFirst(val);
        else if(index == size) addLast(val);
        else {
            for(int i = 0; i < index;i++){
                temp =temp.next;
            }
            Node n = new Node(val);
            n.next = temp.next;
            temp.next = n;
            size++;
        }
    }

    void addLast(int val){
        Node temp = new Node(val);
        if(head == null) {
            head = tail  = temp;
        }
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    void removeFirst(){
        if(head == null ) {
            System.out.println("Data is Empty. ");
            return ;
        }
        Node temp = head.next;
        head = temp;
        size--;
    }

    void removeLast(){
        if(head == null ) {
            System.out.println("Data is Empty. ");
            return ;
        }
        if (head.next == null) {
            head = tail = null;
            return;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
        size--;
        
    }
    void remove(int index){
        if(head == null ) {
            System.out.println("Data is Empty. ");
            return ;
        }
        if (index < 0 || index>size) {
            System.out.println("Invalid Index.");
            return ;
        }
        if (index == 0) {
            removeFirst();
            return ;
        }
        if (index == size) {
            removeLast();
            return ;
        }
        Node temp = head;
        for(int i = 0 ; i < index-1; i++) {
            temp = temp.next;

        }
        temp.next = temp.next.next;
        size--;
        
    }

    int search(int val){
        int count = 0;
        if(head == null ) {
            return -1;
        }
        else{
            Node temp = head;
            while (temp != null) {
                if (temp.val == val) {
                    return  count;
                }
                temp = temp.next; 
                count++;
            }
        }
        return  -1;
    }
    void display(){
        if(head == null ) {
            System.out.println("Data is Empty. ");
            return ;
        }
        else{
            Node temp = head;
            while (temp != null) {
                System.out.print("->"+temp.val);
                temp = temp.next; 
            }
        }
        System.out.println();
        
    }
}
public class LinkListDatastructure {
    public static void main(String[] args) {
        LinkListData list = new LinkListData();
        list.addFirst(10);
        list.addFirst(20);
        list.addLast(50);
        list.addFirst(40);
        list.addFirst(100);
        list.addAtIndex(4, 500);
        // list.removeFirst();
        // list.removeFirst();
        list.display();
        // System.out.println("Size:"+list.size());
        // System.out.println(list.search(50));
        // System.out.println(list.search(1000));
        list.removeLast();
        list.display();
        // list.remove(1);
        // list.display();
        list.remove(3);
        list.display();
        System.out.println(list.size());
        // System.out.println(list.capacity());
        
    }
}
