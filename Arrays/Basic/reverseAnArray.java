package Arrays.Basic;

import java.util.Scanner;

public class reverseAnArray {

    static int[] reverseingArray(int[] arr) {
        
        int [] rArr = new int[arr.length];
        int j = 0;
        for(int i=arr.length-1; i>=0; i--) {
            rArr[j++] = arr[i];
        }
        // Copy reversed array back to original array
        return rArr;
        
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
        int [] ans = reverseingArray(arr);
        System.out.println("Reversed Array:");
        for (int i : ans) {
            System.out.print(i + " ");
        }

    }









}
