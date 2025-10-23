import java.util.Scanner;

public class AirCercle{
     public static void main(String[] args){
          Scanner sc = new Scanner(System.in);
          System.out.print("Donner le rayon : ");
          double r = sc.nextDouble();
          double aire = r*r*Math.PI;
          System.out.println("L'aire du cercle est : " +aire);
          sc.close();
     }
}