package PracticeCode;

import java.util.Scanner;
public class binarysearsh {
    public static void main(String[] args) {
        int arr[] = {10, 23, 28, 35, 58, 58, 80, 90, 100};

        Scanner sc = new Scanner(System.in);

        System.out.print("Search a number: ");
        int target = sc.nextInt();

        int first = 0;
        int last = arr.length - 1;
        boolean found = false;

        while (first <= last) {
            int mid = first + (last - first) / 2;

            if (arr[mid] == target) {
                System.out.println(target +" found at index " + mid);
                found = true;
                break;
            }
            else if (arr[mid] < target) {
                first = mid + 1;
            }
            else {
                last = mid - 1;
            }
        }

        if (!found) {
            System.out.println(target +" not found in this array.");
        }

        sc.close();
    }
}
