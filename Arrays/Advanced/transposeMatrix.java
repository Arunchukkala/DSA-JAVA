package Arrays.Advanced;

import java.util.Scanner;

public class transposeMatrix {


    static int[][] findtranspose(int[][] matrix, int r, int c){

        // to make the in-place matrix;
        // This in-place only works for square matrices

        for(int i=0; i<c;i++){
            for(int j=i; j<r; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        return matrix;

        // int[][] ans = new int[c][r];
        // for(int i=0;i<c;i++){
        //     for(int j=0;j<r; j++){
        //          ans[i][j] =  matrix [j][i];

        //     }
        // }
        // return ans;
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int r = sc.nextInt();
        System.out.println("Enter the number of columns: ");
        int c = sc.nextInt();
        
        int[][] matrix = new int[r][c];
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int[][] transposed = findtranspose(matrix, r, c);
        System.out.println("Transposed matrix:");
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                System.out.print(transposed[i][j] + " ");
            }
            System.out.println();
        }
    }
}
