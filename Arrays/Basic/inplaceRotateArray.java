package Arrays.Basic;

import java.util.Scanner;

public class inplaceRotateArray {

    static int[] rotateArrayInPlace(int[] arr, int k) {
        int n = arr.length;
        k = k % n; // Handle cases where k is greater than n
        reverse(arr, 0, n - 1); // Reverse the entire array
        reverse(arr, 0, k - 1); // Reverse the first k elements
        reverse(arr, k, n - 1); // Reverse the remaining n-k elements
        return arr;
    }
     
    static void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");    
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the number of positions to rotate: ");
        int k = sc.nextInt();
        int[] rotatedArray = rotateArrayInPlace(arr, k);
        System.out.println("Rotated Array:");
        for (int i : rotatedArray) {
            System.out.print(i + " ");
        }
        sc.close();
    }

}
