package ujj;

import java.util.Scanner;
public class q14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USD: ");
        double usd = sc.nextDouble();
        System.out.print("Enter Exchange Rate: ");
        double rate = sc.nextDouble();
        System.out.println("Converted Amount: " + (usd * rate));
    }
}
