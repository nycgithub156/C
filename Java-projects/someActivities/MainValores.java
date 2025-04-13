import java.util.Scanner;

public class MainValores {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int fNum;
        int sNum;

        System.out.println("Enter the first number:");
        fNum = scan.nextInt();

        System.out.println("Enter the second number:");
        sNum = scan.nextInt();

        while (!validateOrder(fNum, sNum)) {
            System.out.println("The first number must be smaller than the second!!!");

            System.out.println("Enter the first number:");
            fNum = scan.nextInt();

            System.out.println("Enter the second number:");
            sNum = scan.nextInt();
        }

        int multThree = countMultThree(fNum,sNum);
        int multFour = countMultFour(fNum, sNum);

        System.out.println();
        System.out.println("There is " + multThree + " numbers which are multiples of 3, and " + multFour + " which are multiples of 4");

        scan.close();
    }

    public static int countMultThree(int num1, int num2){
        int cont = 0;
        
        for (int i = num1; i <= num2; i += 3) {
            if (i % 3 == 0) {
                cont++;
            }
        }

        return cont;
    }

    public static int countMultFour(int num1, int num2){
        int cont = 0;

        for (int j = num1; j <= num2; j += 4) {
            if (j % 4 == 0){
                cont++;
            }
        }

        return cont;
    }

    public static boolean validateOrder(int num1, int num2) {
        if (num1 > num2) return false;

        return true;
    }
}
