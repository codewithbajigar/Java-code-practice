public class Arraylist {
    int arr[];
    int capacity;
    int size = 0;
    Arraylist(int capacity){
        this.capacity = capacity;
        arr=new int[capacity];
    }

    int capacity(){
        return  arr.length;
    }

    int size(){
        return  size;
    }
    
    void removeAll(){
        size = 0;
    }
    void remLast(){
        if(size != 0)
            size--;
        else
            System.out.println("No Element found");
    }
    void addAtIndex(int index, int value) {
        if (index < 0 || index > size) {
            System.out.println("Invalid Index");
            return;
        }
        for (int i = size; i > index; i--) {
            arr[i] = arr[i - 1];
        }
        arr[index] = value;
        size++;
    }

    void  add(int a){
        if(size == arr.length){
            capacity*=2;
            int[] arr1 = new int[capacity];
            for(int i = 0; i<arr.length;i++){
                arr1[i] = arr[i];
            }
            
            arr=arr1;
        }
        arr[size] =a;
        size++;
    }
    void display(){
        
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Arraylist arr = new Arraylist(5);
        arr.add(10);
        arr.add(20);
        arr.add(59);
        System.out.println("Capacity: "+arr.capacity());
        arr.add(89);
        arr.add(5);
        arr.add(50);
        arr.add(89);
        arr.add(5);
        arr.add(50);
        arr.add(100);
        arr.add(25);
        arr.addAtIndex(1, 15);
        arr.display();
        arr.removeAll();
        System.out.println("Size: "+arr.size());
        System.out.println("Capacity: "+arr.capacity());
        arr.remLast();
        arr.display();

    }
}
