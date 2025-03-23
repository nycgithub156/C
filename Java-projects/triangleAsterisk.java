import java.util.Scanner;

public class triangleAsterisk {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int base;
        
        System.out.println("Enter the triangle's base:");
        base = scan.nextInt();

        printTriangle(base);

        scan.close();
    }

    public static void printTriangle(int base){
        
        for (int i = 1; i <= base; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
