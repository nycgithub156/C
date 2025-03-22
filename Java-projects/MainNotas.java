import java.util.Scanner;

public class MainNotas {
    public static void main(String[] args){
        Scanner scan = new Scanner (System.in);

        float[] score = new float[4];

        for (int i = 0; i < 4; i++) {
            System.out.println("Enter the score in the position " + (i + 1) + "(0-10)");
            score[i] = scan.nextFloat();

            while (score[i] < 0 || score[i] > 10) {
                System.out.println("(0-10)!!!Enter again");
                score[i] = scan.nextFloat();
            }
        }

        results(finalConcept(score));

        scan.close();
    }

    public static int finalConcept(float[] arr) {
        float sum = 0;
        float average;

        for (int i = 0; i < 4; i++){
            sum += arr[i];
        }

        average = sum/4;
        
        if (average < 5.9){
            return 1;
        } else if (average >= 6.0 && average <= 7.4){
            return 2;
        } else if (average > 7.4 && average <= 8.9){
            return 3;
        } else if (average > 8.9){
            return 4;
        }
        return 77;
    }

    public static void results(int result) {
        switch(result){
            case 1:
                System.out.println("Concept D - FAILED");
                break;
            case 2:
                System.out.println("Concept C - APPROVED");
                break;
            case 3:
                System.out.println("Concept B - APPROVED");
                break;
            case 4:
                System.out.println("Concept A - HIPER APPROVED");
                break;
            default:
                System.out.println("Invalid option!!!");
                break;
        }
    } 
}
