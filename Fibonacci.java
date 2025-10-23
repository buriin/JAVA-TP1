import java.util.Scanner;

public class Fibonacci{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Combien de termes de Fibonacci : ");
        int k = sc.nextInt();
        
        System.out.println("Les " + k + " premiers termes de Fibonacci sont : ");
        
        long a = 0, b = 1;
        for (int i = 0; i < k; i++) {
            System.out.print(a + " ");
            long temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();
        sc.close();
    }
}