package ujj;

import java.util.Scanner;
public class q5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter length: ");
        double l = input.nextDouble();
        System.out.print("Enter width: ");
        double w = input.nextDouble();
        System.out.println("Perimeter: " + (2 * (l + w)));
    }
}
