import java.util.Scanner;

public class EuclidsAlgorithm{

    public static void main(String[] args) {

        int a;
        int b;

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the first number:");
        a = scan.nextInt();

        System.out.println("Enter the second number:");
        b = scan.nextInt();

        int gcd = euclideanAlgorithm(a, b);
        System.out.println("The greatest common divisor (GCD) is: " + gcd);
        
        scan.close();
    }

    public static int euclideanAlgorithm(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            
            a = b;
            b = remainder;
        }
        return a; 
    }
}
