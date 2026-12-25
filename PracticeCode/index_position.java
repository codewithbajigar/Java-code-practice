package PracticeCode;
public class index_position {
    public static void main(String[] args) {
        int arr[] = {10, 5, 3, 8, 9, 10};
        int len = arr.length;

        int even = 0;
        int odd = 1;

        while (even < len && odd < len) {

            while (even < len && arr[even] % 2 == 0) {
                even += 2;
            }

            while (odd < len && arr[odd] % 2 != 0) {
                odd += 2;
            }

            if (even < len && odd < len) {
                int temp = arr[even];
                arr[even] = arr[odd];
                arr[odd] = temp;
            }
        }

        for (int i = 0; i < len; i++) {
            System.out.println("Index " + i + " : " + arr[i]);
        }
    }
}