package Arrays.Basic;

import java.util.Scanner;

public class isSorted {

    

    public static boolean isSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
       
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        

        System.out.println("Is the array sorted? " + isSort(arr));
    }
}

    // This code defines a method to check if an array is sorted in non-decreasing order.
    // It prompts the user to input the size and elements of the array, then checks if the array is sorted.
    // The result is printed to the console.
   