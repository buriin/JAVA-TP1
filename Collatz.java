import java.util.Scanner;

public class Collatz{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Donner un nombre : ");
        long n = sc.nextLong();
        
        int etapes = 0;
        System.out.println("Suite de Collatz : ");
        
        while (n != 1) {
            System.out.print(n + " → ");
            if (n%2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
            etapes++;
        }
        
        System.out.println("1");
        System.out.println("Nombre d'étapes : " + etapes);
        sc.close();
    }
}