package Arrays.Basic;

import java.util.Scanner;

public class tripletSum {
  public static int findtriplet(int[] arr, int target) {
     int ans = 0;
            for(int i=0;i<arr.length;i++){
                for(int j=i+1;j<arr.length;j++){
                    for(int k=j+1;k<arr.length;k++){
                        if(arr[i] + arr[j] + arr[k] == target) {
                    
                            ans++;
                        }
                    }                 
                  
                    }
                }
                return ans;          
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
        System.out.println("Finding triplets that sum to " + target + ":");
        System.out.println(findtriplet(arr, target));
        
    }
}
