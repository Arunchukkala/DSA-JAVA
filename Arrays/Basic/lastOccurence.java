package Arrays.Basic;

import java.util.Scanner;

public class lastOccurence {


    static int lastOccurences(int[] arr, int x){
        int position = -1;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == x){
                position = i; // Update position to the last occurrence
            }

            
        }
        return position;

    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the size of the array: ");
       int n = sc.nextInt();
         int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the number to find occurrences:" );
        int x = sc.nextInt();

        System.out.println("Last occurrence of " + x + " in the array: "+ lastOccurences(arr, x));

        
        // // Calling the Occurences method
        // int result = Occurences(arr, x);
        
        // // Printing the result
        // System.out.println("Number of occurrences of " + x + ": " + result);
    }
}


