package Arrays.Basic;

import java.util.Arrays;
import java.util.Scanner;

public class kthSmallestLargest {

    public static int[] kth(int[] arr,int k){

        if(k <= 0 || k > arr.length) {
            throw new IllegalArgumentException("k is out of bounds");
        }
        Arrays.sort(arr);
        // Sorting the array to find the kth smallest element
        // The kth smallest element is at index k-1
        // The kth largest element is at index arr.length-k
        int[] ans = new int[]{arr[k-1], arr[arr.length-k]};
        return ans;// k-1 because array indices start from 0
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

        System.out.println("Enter the value of k:");
        int k = sc.nextInt();

        int[] result = kth(arr, k);
        System.out.println("The " + k + "th smallest element is: " + result[0]);
        System.out.println("The " + k + "th largest element is: " + result[1]);


    }

}
