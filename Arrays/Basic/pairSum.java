package Arrays.Basic;

import java.util.Scanner;

public class pairSum {
    //Here we are using nested loop
    // to find the pair of elements in the array that sum up to a given target.
        public static void findPair(int[] arr, int target) {
            for(int i=0;i<arr.length;i++){
                for(int j=i+1;j<arr.length;j++){
                    if(arr[i] + arr[j]== target) {
                        System.out.println("Pair found: (" + arr[i] + ", " + arr[j] + ")");
                        // Exit after finding the first pair
                    }
                    // If no pair is found, print a message
                    else if(i==arr.length-1 && j==arr.length) {
                        System.out.println("No pair found that sums to " + target);
                    }
                }
            }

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

        System.out.println("Enter the target sum:");
        int target = sc.nextInt();
        System.out.println("Finding pairs that sum to " + target + ":");
        findPair(arr, target);
    }
}

