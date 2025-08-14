import java.util.Scanner;

class Algebra{
    int add(int a, int b){
        int sum = a + b;
        return sum;
    }
}

public class main {
    public static void main(String[] args) {
        Algebra obj = new Algebra();
        
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int result = obj.add(x, y);
        System.out.println("The sum is: " + result);
    }
}