package ujj;

import java.util.Scanner;
public class q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two integers: ");
        
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Sum: " + (x + y));
        System.out.println("Diff: " + (x - y));
        System.out.println("Prod: " + (x * y));
        System.out.println("Div: " + (x / y));
    }
}
