package Arrays.Advanced;

public class rotateMatrix {

    //In order to rotate the matrix by 90 degrees clockwise
    //1. Transpose the matrix
    //2. Reverse each row

    static int[][] rotate(int[][] matrix) {
       //transpose matrix
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i; j < matrix[0].length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // reverse each row
        for (int i = 0; i < matrix.length; i++) {

            int j = matrix[i].length - 1;
            while (i < j) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][j];
                matrix[i][j] = temp;
                i++;
                j--;
            }
        }
        return matrix;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] rotated = rotate(matrix);

        for (int[] nums: rotated) {
            for (int n: nums) {
                System.out.print(n + " ");
            }
            System.out.println();
        }
    }
}
