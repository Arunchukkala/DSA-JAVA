package Arrays.Basic;

import java.util.Scanner;

public class smallestOrLargest {

    public static void findsmallandlarge(int[] arr){
        int smallest = arr[0];
        int largest = arr[0];
        
        for(int i = 1; i < arr.length; i++) {
            if(arr[i] < smallest) {
                smallest = arr[i];
            }
            if(arr[i] > largest) {
                largest = arr[i];
            }
        }
        
        System.out.println("Smallest element: " + smallest);
        System.out.println("Largest element: " + largest);
        
      
        // or return largest; based on requirement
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

        System.out.println("Finding smallest and largest elements in the array:");
        findsmallandlarge(arr);

    }
}
