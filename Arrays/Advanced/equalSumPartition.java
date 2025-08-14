package Arrays.Advanced;

import java.util.Scanner;

// we need to partition the array into two equal parts i.e., we need to determine the location/ index where both parts have equal sum
public class equalSumPartition {

    static  boolean partition(int[] arr){

        int total = 0;
        for (int num : arr) {
            total += num;
        }
        if (total % 2 != 0) return false;

       

        int prefixSum = 0;
        for (int i=0; i < arr.length; i++) {   
            prefixSum += arr[i];
            int suffixSum = total - prefixSum;
            if (prefixSum == suffixSum) {
                return true; // Found a partition with equal sum
            }
        }
        return false; // No partition found

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");        
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean result = partition(arr);
        System.out.println("equal partition possible: " + result);
    }
}
