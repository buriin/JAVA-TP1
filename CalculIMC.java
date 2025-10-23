import java.util.Scanner;

public class CalculIMC{
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez votre masse en kg : ");
        double masse = sc.nextDouble();
        System.out.print("Entrez votre taille en m : ");
        double taille = sc.nextDouble();
        double imc = masse/(taille*taille);
        System.out.println("Votre IMC est : " +imc);
        sc.close();
     }
}