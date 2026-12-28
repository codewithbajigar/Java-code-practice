package ArraysAndVectorPractice.ArrayAndVectorPractice;

public class MaximumInArray {
    public static void main(String[] args) {
        int[] arr={10,20,493,4,90};
        int max = arr[0];
        for(int i:arr){
            if(i > max){
                max = i;
            }
        }
        System.out.println("Max:"+max);
    }
}
