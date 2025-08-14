package Arrays.Basic;

class maxOfArrays {

    void max(){
        int[] arr = new int []{7,5,8,4,3,9,4,5,6,2};
        int max = arr[0];

        
        for(int i = 0; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
            System.out.println("Maximum value in arr is : " + max);
        
    }

        
    void equals(){

        int[] arr = new int[]{1,5,3};

    int x = 5;
    int y = -1;
     for(int i=0; i<arr.length; i++){
        if(arr[i]==x){
            y = i;
            break;
            
        }
        
    
        }
        if(y == -1){
            System.out.println("Element not found");
        } else {
            System.out.println("Element " + x + " is found at index " + y);
        
       
        }
     }
    
    




public static void main(String[] args) {
    maxOfArrays obj = new maxOfArrays();
    //obj.max();
    obj.equals();
    
}
}