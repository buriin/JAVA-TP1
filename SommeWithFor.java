import java.util.Scanner;

public class SommeWithFor{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Donner un nombre : ");
        int n = sc.nextInt();
        
        int sommeFor = 0;
        for (int i = 1; i <= n; i++) {
            sommeFor += i;
        }
        System.out.println("La somme est : " +sommeFor);

        sc.close();
    }
}