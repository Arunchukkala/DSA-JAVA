package Arrays.Basic;

import java.util.Scanner;

public class secondMinimum {

    // I've written a method to find Second Maximum in Notebook
    // Mark the max and Integer.Minvalue
    // Iterate through the array and find the second maximum
    public static int findMinimum(int[] arr) {
        int min = Integer.MAX_VALUE;
        

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                   
                min = arr[i];
            }
        }
        return min;
    }
        // Return the minimum value found in the array
       

       static int findSecondMinimum(int[] arr) {
       int Min = findMinimum(arr);
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == Min) {
                arr[i] = Integer.MAX_VALUE; // Mark the minimum element
            }
        }
         int secondMin = findMinimum(arr); // Find the new minimum which is the second minimum
         return secondMin; // Return the second minimum value
         

    }
      
        

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the size of the array: ");    
            int n = sc.nextInt();
            int[] arr = new int[n];
            System.out.print("Enter the elements of the array:");
            for (int i = 0; i < arr.length; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("Finding second minimum element in the array:"+ findSecondMinimum(arr));
        }

}
