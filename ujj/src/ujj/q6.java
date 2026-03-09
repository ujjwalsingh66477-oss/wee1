package ujj;

import java.util.Scanner;
public class q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side length: ");
        double side = sc.nextDouble();
        System.out.println("Area: " + (side * side));
    }
}