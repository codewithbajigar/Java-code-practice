package PracticeCode;
public class linearsearch {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };
        int target = 30 ,i;
        boolean found = false;

        for (i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Element " + target + " found in the array at index " + i + ".");
        } else {
            System.out.println("Element " + target + " not found in the array.");
        }
    }
}
