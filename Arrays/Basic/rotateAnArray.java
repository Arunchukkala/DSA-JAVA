package Arrays.Basic;

import java.util.Scanner;


// This class contains a method to rotate an array by k positions
// The rotation is done in such a way that the last k elements are moved to the front
// This method uses o(n) time complexity and o(n) space complexity
// The main method takes input from the user for the size of the array, the elements of the array, and the number of positions to rotate
// Finally, it prints the rotated array in a different array

// this method takes extra space to store the rotated array
// Check next code snippet for an in-place rotation method
public class rotateAnArray {

    static int[] rotatingArray(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // Handle cases where k is greater than n
        int [] ans = new int[n];
        int j = 0;

        for( int i = n-k; i < n ; i++) {
            ans[j++] = arr[i];
        }

        for (int i=0; i< n-k; i++) {
            ans[j++] = arr[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the number of positions to rotate: ");
        int k = sc.nextInt();
        
        int[] rotatedArray = rotatingArray(arr, k);
        System.out.println("Rotated Array:");
        for (int i : rotatedArray) {
            System.out.print(i + " ");
        }
    }

}
