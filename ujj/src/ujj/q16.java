package ujj;

public class q16{
    public static void main(String[] args) {
        // Logical AND
        boolean andRes = (5 > 3) && (8 > 5);
        // Logical OR
        boolean orRes = (5 > 3) || (2 > 5);
        // Logical NOT
        boolean notRes = !(5 == 10);
        
        System.out.println("AND Result: " + andRes);
        System.out.println("OR Result: " + orRes);
        System.out.println("NOT Result: " + notRes);
    }
}