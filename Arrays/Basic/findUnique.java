package Arrays.Basic;

import java.util.Scanner;

public class findUnique {

    public static int FU(int[] arr){

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if( arr[i] == arr[j]){
                    arr[i] = -1; // Marking the duplicate element
                    arr[j] = -1; // Marking the duplicate element
                   
                }
            }
            
            }
        
        int ans = -1;
        for(int i=0;i<arr.length;i++){
            if(arr[i] != -1){
                ans = arr[i];
                break;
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

        // int uniqueElement = FU(arr);
        // // If uniqueElement is -1, it means no unique element was found
        // if(uniqueElement != -1) {
        //     System.out.println("The unique element in the array is: " + uniqueElement);
        // } else {
        //     System.out.println("No unique element found in the array.");
        // }

        System.out.println("Finding unique element in the array:" + FU(arr));
    }
}

