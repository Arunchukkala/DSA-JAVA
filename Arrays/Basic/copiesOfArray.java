package Arrays.Basic;

import java.util.Arrays;

public class copiesOfArray {

    void printloop(int[] arr) {

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
}    

    public static void main(String[] args) {
        copiesOfArray obj = new copiesOfArray();
        int[] arr = {1, 2, 3, 4, 5};
        
        // Creating a copy of the array
        int[] arr_2 = Arrays.copyOfRange(arr, 2, arr.length);
        // arr_2[0] = 10;
        // arr_2[1] = 20;

         // Using the printloop method
        System.out.println("Original Array:");
        obj.printloop(arr);
        // Printing the copied array
        System.out.println();
        System.out.println("Copied Array:");
        obj.printloop(arr_2);
        System.out.println();
        
       
    }
}

