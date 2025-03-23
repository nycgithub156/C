import java.util.Scanner;

public class MainCaixaEletronico {
    private static float balance;

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int op;

        System.out.println("What is your initial balance?");
        balance = scan.nextFloat();

        while (!validateValue(balance)) {
            System.out.println("Enter a positive value!!!");
            balance = scan.nextFloat();
        }

        do {
            printOptions();
            op = scan.nextInt();
            selectedOption(op, scan);
            System.out.println();
        } while(op != 0);
        
        scan.close();
    }

    public static void printOptions(){
        System.out.println("--  Options --");
        System.out.println("|------------------------|");
        System.out.println("(1) - Current balance");
        System.out.println("(2) - Make deposit");
        System.out.println("(3) - Withdrawal");
        System.out.println("(0) - Exit");
        System.out.println("|------------------------|");
    }

    public static void selectedOption(int op, Scanner scan){
        switch(op) {
            case 1:
                currentBalance();
                break;
            case 2:
                makeDeposit(scan);
                break;
            case 3:
                withdrawal(scan);
                break;
            case 0:
                exit();
                break;
            default:
                System.out.println("Invalid option!!!");
                break;
        }
    }

    public static void currentBalance() {
        System.out.println("Your current balance is R$ " + balance);
    }

    public static void makeDeposit(Scanner scan) {
        System.out.println("Enter the amount to deposit:");
        float depositAmount = scan.nextFloat();

        if (validateValue(depositAmount)) {
            balance += depositAmount;
            System.out.println("Deposited: R$ " + depositAmount);
            currentBalance();
        } else {
            System.out.println("Invalid deposit amount. It must be positive.");
        }
    }

    public static void withdrawal(Scanner scan) {
        System.out.println("Enter the amount to withdraw:");
        float withdrawAmount = scan.nextFloat();


        if (validateValue(withdrawAmount)){
            if (withdrawAmount <= balance){
                balance -= withdrawAmount;
                System.out.println("Withdrawn: R$ " + withdrawAmount);
                currentBalance();
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Invalid withdrawal amount. It must be positive.");
        }
    }

    public static void exit() {
        System.out.println("Thank you for using the ATM!");
    }

    public static boolean validateValue (float value) {
        
        if (value < 0) return false;
        
        return true;
    }
}