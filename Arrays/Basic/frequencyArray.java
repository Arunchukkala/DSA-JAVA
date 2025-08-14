package Arrays.Basic;


// This class contains a method to count the frequency of elements in an array
// in thwe question the gave the max element in array is 10^5
// The frequency array will store the count of each element from 1 to 10^5

import java.util.Scanner;

public class frequencyArray {

    static int[] frequencyCount(int[] arr){
        int[] freq = new int[100005]; // Create frequency array of size 100005

        // Count frequency of each element
        for (int i = 0; i < arr.length; i++) {
          
                freq[arr[i]]++;
            }
        

        return freq; // Return the frequency array
        }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array (0 to " + n + "): ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int[] freq = frequencyCount(arr);
        
        System.out.println("Enter number of queries: ");
        int q = sc.nextInt();
        while (q-- > 0) {
            System.out.print("Enter element to query frequency: ");
            int element = sc.nextInt();
            if (freq[element] > 0) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }

}
