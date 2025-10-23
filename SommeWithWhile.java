import java.util.Scanner;

public class SommeWithWhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Donner un nombre : ");
        int n = sc.nextInt();

        int sommeWhile = 0;
        int i = 1;
        while (i <= n) {
            sommeWhile += i;
            i++;
        }
        System.out.println("La somme est : " +sommeWhile);
        
        sc.close();
    }
}