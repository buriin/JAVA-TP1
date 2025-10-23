import java.util.Scanner;

public class Somme{
     public static void main(String[] args){
          Scanner sc = new Scanner(System.in);
          System.out.print("donner un nombre : ");
          int n1 = sc.nextInt();
          System.out.print("donner un autre nombre : ");
          int n2 = sc.nextInt();
          int res = n1+n2;
          System.out.println("la somme est " + res);
          sc.close();
     }

}