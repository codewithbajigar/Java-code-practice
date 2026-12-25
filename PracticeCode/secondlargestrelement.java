package PracticeCode;
public class secondlargestrelement {
    public static void main(String[] args) {
        int arr[]={10,20,30,50,15,43,89};
        int second=0;
        int max=0;
        for(int x:arr){
            if(x>max){
                second=max;
                max=x;
            }

            if (x>second && x<max) {
                second=x;
                
            }


        }
        System.out.println("Second Largest Element:"+second);
                
        
    }
}
