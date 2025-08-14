package Arrays.Advanced;

import java.util.Scanner;

public class sumOfValuesInRange {

    static int[] makeprefix(int[] arr){
        int n = arr.length;

        for(int i=1; i<n; i++){
            arr[i] += arr[i-1]; // In-place modification
        }
        return arr;
    }

    

        
       // Sum from start to r
       // return prefix[r] - (l > 0 ? prefix[l - 1] : 0);

    
        // If l is 0, we return prefix[r] directly
        // Otherwise, we subtract the prefix sum up to l-1
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n+1]; // +1 to accommodate 1-based indexing
        System.out.println("Enter the elements of the array:");
        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
        }
         int[] prefix = makeprefix(arr);
        System.out.println("Enter the number of queries: ");
        int q = sc.nextInt();
        while (q > 0) {
            System.out.println("Enter the range (l r): ");
            int l = sc.nextInt();
            int r = sc.nextInt();
            
            int ans= prefix[r] - prefix[l - 1]; 
            System.out.println("Sum " + ans);
            q--;
        }

    }

}
