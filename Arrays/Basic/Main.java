package Arrays.Basic;


class ArrayExample{

    void MultiArray() {

        int[][] arr = new int[][]{
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println("Sum of MultiArray: " + sum);
    }

   public void demoArrays(){

        int [] age = new int[3];
        float [] weights = new float[3];
        String [] names = new String[3];


        age = new int[]{25, 30, 35};
        System.out.println("Age at index 0: " + age[0]);
        System.out.println("Age at index 1: " + age[1]);
        System.out.println("Age at index 2: " + age[2]);

        weights = new float[]{60.5f, 70.0f, 80.5f};
        System.out.println("Weight at index 0: " + weights[0]);
        System.out.println("Weight at index 1: " + weights[1]);
        System.out.println("Weight at index 2: " + weights[2]);

        names = new String[]{"Alice", "Bob", "Charlie"};
        System.out.println("Name at index 0: " + names[0]);
        System.out.println("Name at index 1: " + names[1]);
        System.out.println("Name at index 2: " + names[2]);
    }
} 
public class Main {
    public static void main (String[] args) {
        
        ArrayExample obj = new ArrayExample();
       obj.MultiArray();
    }

}
