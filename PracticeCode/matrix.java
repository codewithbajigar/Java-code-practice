package PracticeCode;
import java.util.Arrays;

public class matrix {
    public static void main(String[] args) {
        int[][] matrix = { {1, 2, 3}, {4, 5} };
        int x = matrix[1][0];  // 4
        // [[1, 2, 3], [4, 5]]
        Arrays.deepToString(matrix);

        for (int i = 0; i < x.length; ++i) {
        for(int j = 0; j < x[i].length; ++j) {
            System.out.println(a[i][j]);
        }
        }
        // Outputs: 1 2 3 4 5 6 7 

    }
}
