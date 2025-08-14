package Arrays.Advanced;

import java.util.Scanner;

public class prefixSum {

    public int[] prefixedSum(int[] arr){
        int n =arr.length;
        int[] pref = new int [n];
        pref[0] = arr[0]; // First element is the same
        for(int i=1; i<n; i++){
            pref[i] = pref[i-1] + arr[i];
            
        }
        return pref;
    }

    static int[] inplaceMakePrefixSum(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            arr[i] += arr[i - 1]; // In-place modification
        }
        return arr;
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
        // Using non-static method for prefix sum which returns a new array

        // prefixSum ps = new prefixSum();
        // int[] pref = ps.prefixedSum(arr);

        // Using the static method for in-place prefix sum
        int [] pref = inplaceMakePrefixSum(arr);
        System.out.println("Prefix Sum Array:");
        for (int i : pref) {
            System.out.print(i + " ");
        }
    }
}
