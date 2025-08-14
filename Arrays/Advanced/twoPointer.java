
// we have been using this code to move o's to the left and 1's to the right
// Also can be used to move even numbers to the left and odd numbers to the right
// This is a two-pointer approach that sorts an array of 0s and 1s

package Arrays.Advanced;

import java.util.Scanner;

public class twoPointer {

    static int[] swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        return arr;
    }

    static int[] twoPointer(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
           
            // if (arr[left] == 1 &&  arr[right] == 0) {
            if (arr[left] %2 == 1 &&  arr[right] % 2 == 0) {
                swap(arr, left, right);
                left++;
                right--;
            }
            //  else if (arr[left] == 0) {
                else if (arr[left] % 2 == 0) {
                left++; 
            }
            //else if (arr[right] == 1) {
            else if (arr[right] % 2 == 1) {
                right--;
            } 
        }
        return arr; // Return the modified array
    }

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");        
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array (0s and 1s only):");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int[] sortedArray = twoPointer(arr);
        // System.out.println("Sorted Array (0s followed by 1s):");
        System.out.println("Sorted Array (Even numbers followed by Odd numbers):");
        for (int num : sortedArray) {
            System.out.print(num + " ");
        }
    }
}
